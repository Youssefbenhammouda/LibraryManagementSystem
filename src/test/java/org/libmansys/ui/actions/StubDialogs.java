package org.libmansys.ui.actions;

import org.libmansys.model.ItemType;
import org.libmansys.ui.Dialogs;

import java.util.*;

/** Test double: returns fixed answers and records the messages. A null answer means the user cancelled. */
class StubDialogs implements Dialogs {
    ItemType type = ItemType.BOOK;
    Integer id = 7;
    String text = "Amina";
    final List<String> messages = new ArrayList<>();

    @Override
    public Optional<ItemType> askType() {
        return Optional.ofNullable(type);
    }

    @Override
    public OptionalInt askInt(String prompt) {
        return id == null ? OptionalInt.empty() : OptionalInt.of(id);
    }

    @Override
    public Optional<String> askText(String prompt) {
        return Optional.ofNullable(text);
    }

    @Override
    public Optional<Double> askDouble(String prompt) {
        return Optional.empty();
    }

    @Override
    public Optional<Date> askDate(String prompt) {
        return Optional.empty();
    }

    @Override
    public void show(String message) {
        messages.add(message);
    }

    @Override
    public void showList(String title, List<String> lines) {
        messages.addAll(lines);
    }
}