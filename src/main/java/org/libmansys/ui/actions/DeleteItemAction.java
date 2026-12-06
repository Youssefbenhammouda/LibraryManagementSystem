package org.libmansys.ui.actions;

import org.libmansys.service.LibraryService;
import org.libmansys.ui.Dialogs;
import org.libmansys.ui.MenuAction;

/** Deletes an item from its id. */
public class DeleteItemAction implements MenuAction {
    private final LibraryService service;
    private final Dialogs dialogs;

    public DeleteItemAction(LibraryService service, Dialogs dialogs) {
        this.service = service;
        this.dialogs = dialogs;
    }

    @Override
    public String label() {
        return "Remove Value";
    }

    @Override
    public void execute() {
        dialogs.askType().ifPresent(type ->
                dialogs.askInt("Item id:").ifPresent(id -> {
                    if (service.delete(type, id)) {
                        dialogs.show("Deleted.");
                    } else {
                        dialogs.show("No item with id " + id);
                    }
                }));
    }
}