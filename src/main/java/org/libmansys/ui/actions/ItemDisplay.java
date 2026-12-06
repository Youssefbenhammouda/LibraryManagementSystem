package org.libmansys.ui.actions;

import org.libmansys.model.Item;
import org.libmansys.ui.Dialogs;

import java.text.SimpleDateFormat;
import java.util.List;

/** Turns items into text for the dialogs. */
final class ItemDisplay {
    private ItemDisplay() {
    }

    static String describe(Item item) {
        String year = new SimpleDateFormat("yyyy").format(item.getYear());
        return item.getItemID() + " | " + item.getItemName() + " | " + item.getMaker()
                + " | " + year + " | " + item.getGenre() + " | " + item.getItemCost();
    }

    static void showItems(Dialogs dialogs, String title, List<? extends Item> items) {
        if (items.isEmpty()) {
            dialogs.show("No items found.");
            return;
        }
        dialogs.showList(title, items.stream().map(ItemDisplay::describe).toList());
    }
}