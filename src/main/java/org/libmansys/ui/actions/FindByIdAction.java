package org.libmansys.ui.actions;

import org.libmansys.service.LibraryService;
import org.libmansys.ui.Dialogs;
import org.libmansys.ui.MenuAction;

/** Shows one item from its id. */
public class FindByIdAction implements MenuAction {
    private final LibraryService service;
    private final Dialogs dialogs;

    public FindByIdAction(LibraryService service, Dialogs dialogs) {
        this.service = service;
        this.dialogs = dialogs;
    }

    @Override
    public String label() {
        return "Retrieve Items based on id";
    }

    @Override
    public void execute() {
        dialogs.askType().ifPresent(type ->
                dialogs.askInt("Item id:").ifPresent(id ->
                        service.byId(type, id).ifPresentOrElse(
                                item -> dialogs.show(ItemDisplay.describe(item)),
                                () -> dialogs.show("No item with id " + id))));
    }
}