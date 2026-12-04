package org.libmansys.model;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class MakerTest {

    private static final Date ANY_DATE = new Date(0);

    @Test
    void bookMakerIsTheAuthor() {
        Item book = new Book("Dune", 1, 20.0, "Frank Herbert", "9780441013593", ANY_DATE, "Sci-Fi");

        assertEquals("Frank Herbert", book.getMaker());
    }

    @Test
    void cdMakerIsTheArtist() {
        Item cd = new CD("Thriller", 2, 12.5, "Michael Jackson", ANY_DATE, "Pop");

        assertEquals("Michael Jackson", cd.getMaker());
    }

    @Test
    void dvdMakerIsTheDirector() {
        Item dvd = new DVD("Inception", 3, 15.0, "Christopher Nolan", ANY_DATE, "Thriller");

        assertEquals("Christopher Nolan", dvd.getMaker());
    }

    @Test
    void yearAndGenreAreSharedByAllItems() {
        Item cd = new CD("Thriller", 2, 12.5, "Michael Jackson", ANY_DATE, "Pop");

        assertAll(
                () -> assertEquals(ANY_DATE, cd.getYear()),
                () -> assertEquals("Pop", cd.getGenre())
        );
    }
}
