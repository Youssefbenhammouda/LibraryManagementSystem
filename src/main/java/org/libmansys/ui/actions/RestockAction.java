package org.libmansys.ui.actions;

import org.libmansys.service.LibraryService;
import org.libmansys.ui.Dialogs;
import org.libmansys.ui.MenuAction;

/** Puts a rented item back on the shelf. */
public class RestockAction implements MenuAction {
    private final LibraryService service;
    private final Dialogs dialogs;

    public RestockAction(LibraryService service, Dialogs dialogs) {
        this.service = service;
        this.dialogs = dialogs;
    }

    @Override
    public String label() {
        return "Restock";
    }

    @Override
    public void execute() {
        dialogs.askType().ifPresent(type ->
                dialogs.askInt("Item id:").ifPresent(id -> {
                    if (service.restock(type, id)) {
                        dialogs.show("Item is available again.");
                    } else {
                        dialogs.show("Item not found or not rented.");
                    }
                }));
    }
}