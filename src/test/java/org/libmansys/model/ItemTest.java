package org.libmansys.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class ItemTest {

    private Book book;

    @BeforeEach
    void setUp() {
        book = new Book("Dune", 1, 20.0, "Frank Herbert", "9780441013593", new Date(0), "Sci-Fi");
    }

    private Book bookWithCost(double cost) {
        return new Book("Other", 2, cost, "Author", "isbn", new Date(0), "Genre");
    }

    @ParameterizedTest(name = "cost 20.0 vs {0} -> {1}")
    @CsvSource({
            "10.0, -1",
            "20.0, 0",
            "30.0, 1"
    })
    void compareToOrdersByCostDescending(double otherCost, int expected) {
        assertEquals(expected, book.compareTo(bookWithCost(otherCost)));
    }

    @Test
    void equalItemsHaveSameNameIdAndCost() {
        Book same = new Book("Dune", 1, 20.0, "Someone else", "other-isbn", new Date(1000), "Drama");

        assertEquals(book, same);
        assertEquals(book.hashCode(), same.hashCode());
    }

    @Test
    void itemsWithDifferentIdAreNotEqual() {
        Book different = new Book("Dune", 99, 20.0, "Frank Herbert", "9780441013593", new Date(0), "Sci-Fi");

        assertNotEquals(book, different);
    }

    @Test
    void itemsOfDifferentTypesAreNotEqual() {
        CD cd = new CD("Dune", 1, 20.0, "Frank Herbert", new Date(0), "Sci-Fi");

        assertNotEquals(book, cd);
    }

    @Test
    void settersUpdateCommonFields() {
        book.setItemName("Dune Messiah");
        book.setItemID(5);
        book.setItemCost(15.5);

        assertAll(
                () -> assertEquals("Dune Messiah", book.getItemName()),
                () -> assertEquals(5, book.getItemID()),
                () -> assertEquals(15.5, book.getItemCost())
        );
    }
}
