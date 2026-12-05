package org.libmansys.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.libmansys.model.Book;
import org.libmansys.model.CD;
import org.libmansys.model.DVD;
import org.libmansys.model.ItemType;

import java.util.Date;
import java.time.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class LibraryServiceTest {
    private InMemoryItemRepository<Book> books;
    private InMemoryItemRepository<CD> cds;
    private InMemoryItemRepository<DVD> dvds;
    private LibraryService service;

    @BeforeEach
    void setUp() {
        books = new InMemoryItemRepository<>();
        cds = new InMemoryItemRepository<>();
        dvds = new InMemoryItemRepository<>();
        service = new LibraryService(books, cds, dvds);
    }

    @Test
    void byIdUnknownIsEmpty() {
        assertTrue(service.byId(ItemType.BOOK, 999).isEmpty());
    }

    @Test
    void allNamesUsesTheRepositoryOfTheGivenType() {
        cds.create(newCd(1, "Thriller"));

        assertEquals(1, service.allNames(ItemType.CD).size());
        assertTrue(service.allNames(ItemType.BOOK).isEmpty());
    }

    @Test
    void byMakerReturnsOnlyItemsOfThatMaker() {
        books.create(newBook(1, "Dune", "Herbert"));
        books.create(newBook(2, "Emma", "Austen"));

        assertEquals(1, service.byMaker(ItemType.BOOK, "austen").size());
    }

    @ParameterizedTest
    @CsvSource({"BOOK, 2", "CD, 1", "DVD, 0"})
    void countReturnsTheNumberOfItemsOfThatType(ItemType type, int expected) {
        books.create(newBook(1, "Dune", "Herbert"));
        books.create(newBook(2, "Emma", "Austen"));
        cds.create(newCd(3, "Thriller"));

        assertEquals(expected, service.count(type));
    }

    @Test
    void alphabeticalUsesTheRepositoryOfTheGivenType() {
        cds.create(newCd(1, "Thriller"));
        cds.create(newCd(2, "Bad"));

        assertEquals(2, service.alphabetical(ItemType.CD).size());
        assertTrue(service.alphabetical(ItemType.BOOK).isEmpty());
    }

    @Test
    void alphabeticalIgnoresCase() {
        books.create(newBook(1, "banana", "A"));
        books.create(newBook(2, "Apple", "B"));
        books.create(newBook(3, "cherry", "C"));

        assertEquals("Apple", service.alphabetical(ItemType.BOOK).get(0).getItemName());
        assertEquals("cherry", service.alphabetical(ItemType.BOOK).get(2).getItemName());
    }

    @Test
    void sortedByYearAscendingPutsTheOldestFirst() {
        books.create(newBook(1, "Dune", "Herbert", yearOf(1965)));
        books.create(newBook(2, "Emma", "Austen", yearOf(1815)));

        assertEquals(2, service.sortedByYear(ItemType.BOOK, true).get(0).getItemID());
    }

    @Test
    void sortedByYearDescendingPutsTheNewestFirst() {
        books.create(newBook(1, "Dune", "Herbert", yearOf(1965)));
        books.create(newBook(2, "Emma", "Austen", yearOf(1815)));

        assertEquals(1, service.sortedByYear(ItemType.BOOK, false).get(0).getItemID());
    }

    @Test
    void randomOnEmptyTypeIsEmpty() {
        assertTrue(service.random(ItemType.DVD).isEmpty());
    }

    @Test
    void randomReturnsAnItemOfTheGivenType() {
        cds.create(newCd(1, "Thriller"));

        assertEquals(1, service.random(ItemType.CD).orElseThrow().getItemID());
    }

    @Test
    void latestReturnsTheItemWithTheMostRecentYear() {
        books.create(newBook(1, "Dune", "Herbert", yearOf(1965)));
        books.create(newBook(2, "Emma", "Austen", yearOf(1815)));

        assertEquals(1, service.latest(ItemType.BOOK).orElseThrow().getItemID());
    }

    @Test
    void latestOnEmptyTypeIsEmpty() {
        assertFalse(service.latest(ItemType.BOOK).isPresent());
    }

    private Book newBook(int id, String name, String author) {
        return newBook(id, name, author, new Date(0));
    }

    private Book newBook(int id, String name, String author, Date year) {
        return new Book(name, id, 10.0, author, "isbn", year, "genre");
    }

    private CD newCd(int id, String name) {
        return newCd(id, name, new Date(0));
    }

    private CD newCd(int id, String name, Date year) {
        return new CD(name, id, 10.0, "artist", year, "genre");
    }

    private Date yearOf(int y) {
        return Date.from(LocalDate.of(y, 1, 1).atStartOfDay(ZoneOffset.UTC).toInstant());
    }

    @Test
    void renameChangesTheNameOfTheItem() {
        books.create(newBook(1, "Dune", "Herbert"));

        assertTrue(service.rename(ItemType.BOOK, 1, "Emma"));
        assertEquals("Emma", service.byId(ItemType.BOOK, 1).orElseThrow().getItemName());
    }

    @Test
    void renameUnknownIdReturnsFalse() {
        assertFalse(service.rename(ItemType.BOOK, 999, "Emma"));
    }

    @Test
    void deleteRemovesTheItem() {
        books.create(newBook(1, "Dune", "Herbert"));

        assertTrue(service.delete(ItemType.BOOK, 1));
        assertTrue(service.byId(ItemType.BOOK, 1).isEmpty());
    }

    @Test
    void deleteUnknownIdReturnsFalse() {
        assertFalse(service.delete(ItemType.BOOK, 999));
    }

    @Test
    void rentTwiceReturnsFalseTheSecondTime() {
        books.create(newBook(1, "Dune", "Herbert"));

        assertTrue(service.rent(ItemType.BOOK, 1, "Amina"));
        assertFalse(service.rent(ItemType.BOOK, 1, "Youssef"));
    }

    @Test
    void rentUnknownIdReturnsFalse() {
        assertFalse(service.rent(ItemType.BOOK, 999, "Amina"));
    }

    @Test
    void restockMakesTheItemAvailableAgain() {
        books.create(newBook(1, "Dune", "Herbert"));
        service.rent(ItemType.BOOK, 1, "Amina");

        assertTrue(service.restock(ItemType.BOOK, 1));
        assertFalse(service.isRented(ItemType.BOOK, 1));
    }

    @Test
    void restockAnItemThatWasNotRentedReturnsFalse() {
        books.create(newBook(1, "Dune", "Herbert"));

        assertFalse(service.restock(ItemType.BOOK, 1));
    }

    @Test
    void createCdAddsItToTheCdRepository() {
        service.createCd(newCd(1, "Thriller"));

        assertEquals(1, service.count(ItemType.CD));
        assertEquals(0, service.count(ItemType.BOOK));
    }

}