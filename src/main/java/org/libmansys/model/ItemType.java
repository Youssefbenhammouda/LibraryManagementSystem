package org.libmansys.model;

import java.util.Arrays;
import java.util.Optional;

public enum ItemType {
    BOOK("Book"),
    CD("CD"),
    DVD("DVD");

    private final String label;

    ItemType(String label) {
        this.label = label;
    }

    public String label() {
        return label;
    }

    /** Matches the label the user typed, ignoring case; empty when nothing matches. */
    public static Optional<ItemType> fromLabel(String text) {
        if (text == null) {
            return Optional.empty();
        }
        String wanted = text.trim();
        return Arrays.stream(values())
                .filter(type -> type.label.equalsIgnoreCase(wanted))
                .findFirst();
    }
}
