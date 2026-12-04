package org.libmansys.Items;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.*;

class CDTest {

    @Test
    void constructorStoresAllFields() {
        Date released = new Date(0);

        CD cd = new CD("Thriller", 2, 12.5, "Michael Jackson", released, "Pop");

        assertAll(
                () -> assertEquals("Thriller", cd.getItemName()),
                () -> assertEquals(2, cd.getItemID()),
                () -> assertEquals(12.5, cd.getItemCost()),
                () -> assertEquals("Michael Jackson", cd.getArtist()),
                () -> assertEquals(released, cd.getYear()),
                () -> assertEquals("Pop", cd.getGenre())
        );
    }
}
