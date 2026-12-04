package org.libmansys.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ItemTypeTest {

    @ParameterizedTest(name = "fromLabel(\"{0}\") = {1}")
    @CsvSource({
            "Book, BOOK",
            "book, BOOK",
            "CD, CD",
            "cd, CD",
            "DvD, DVD",
            "' dvd ', DVD"
    })
    void matchesLabelIgnoringCaseAndSpaces(String text, ItemType expected) {
        assertEquals(Optional.of(expected), ItemType.fromLabel(text));
    }

    @Test
    void unknownLabelIsEmpty() {
        assertEquals(Optional.empty(), ItemType.fromLabel("magazine"));
    }

    @Test
    void nullLabelIsEmpty() {
        assertEquals(Optional.empty(), ItemType.fromLabel(null));
    }

    @Test
    void labelIsHumanReadable() {
        assertEquals("Book", ItemType.BOOK.label());
    }
}
