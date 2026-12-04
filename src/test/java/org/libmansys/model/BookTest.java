package org.libmansys.model;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    @Test
    void constructorStoresAllFields() {
        Date published = new Date(0);

        Book book = new Book("Dune", 1, 20.0, "Frank Herbert", "9780441013593", published, "Sci-Fi");

        assertAll(
                () -> assertEquals("Dune", book.getItemName()),
                () -> assertEquals(1, book.getItemID()),
                () -> assertEquals(20.0, book.getItemCost()),
                () -> assertEquals("Frank Herbert", book.getAuthor()),
                () -> assertEquals("9780441013593", book.getIsbn()),
                () -> assertEquals(published, book.getYear()),
                () -> assertEquals("Sci-Fi", book.getGenre())
        );
    }
}
