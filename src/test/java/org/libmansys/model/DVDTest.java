package org.libmansys.model;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class DVDTest {

    @Test
    void constructorStoresAllFields() {
        Date released = new Date(0);

        DVD dvd = new DVD("Inception", 3, 15.0, "Christopher Nolan", released, "Thriller");

        assertAll(
                () -> assertEquals("Inception", dvd.getItemName()),
                () -> assertEquals(3, dvd.getItemID()),
                () -> assertEquals(15.0, dvd.getItemCost()),
                () -> assertEquals(released, dvd.getYear()),
                () -> assertEquals("Thriller", dvd.getGenre())
        );
    }

    @Test
    void getDirectorReturnsTheDirector() {
        DVD dvd = new DVD("Inception", 3, 15.0, "Christopher Nolan", new Date(0), "Thriller");

        assertEquals("Christopher Nolan", dvd.getDirector());
    }
}
