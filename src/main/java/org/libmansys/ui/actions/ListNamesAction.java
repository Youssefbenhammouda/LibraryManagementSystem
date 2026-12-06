package org.libmansys.ui.actions;

import org.libmansys.service.LibraryService;
import org.libmansys.ui.Dialogs;
import org.libmansys.ui.MenuAction;

/** Shows the names of all the items of one type. */
public class ListNamesAction implements MenuAction {
    private final LibraryService service;
    private final Dialogs dialogs;

    public ListNamesAction(LibraryService service, Dialogs dialogs) {
        this.service = service;
        this.dialogs = dialogs;
    }

    @Override
    public String label() {
        return "Retrieve All Names";
    }

    @Override
    public void execute() {
        dialogs.askType().ifPresent(type -> {
            var names = service.allNames(type);
            if (names.isEmpty()) {
                dialogs.show("No items found.");
            } else {
                dialogs.showList("All " + type.label() + " names", names);
            }
        });
    }
}