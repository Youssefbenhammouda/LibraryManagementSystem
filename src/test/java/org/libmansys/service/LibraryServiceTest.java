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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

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

    private Book newBook(int id, String name, String author) {
        return new Book(name, id, 10.0, author, "isbn", new Date(0), "genre");
    }

    private CD newCd(int id, String name) {
        return new CD(name, id, 12.5, "Michael Jackson", new Date(0), "Pop");
    }
}