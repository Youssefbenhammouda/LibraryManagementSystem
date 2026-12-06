package org.libmansys.ui;

import org.libmansys.model.ItemType;

import java.util.*;

/** Everything the menu actions need from the user. A cancelled dialog gives an empty result. */
public interface Dialogs {
    Optional<ItemType> askType();

    OptionalInt askInt(String prompt);

    Optional<String> askText(String prompt);

    Optional<Double> askDouble(String prompt);

    Optional<Date> askDate(String prompt);

    void show(String message);

    void showList(String title, List<String> lines);
}