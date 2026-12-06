package org.libmansys.ui.actions;

import org.libmansys.service.LibraryService;
import org.libmansys.ui.Dialogs;
import org.libmansys.ui.MenuAction;

/** Shows a random item of one type. */
public class RandomItemAction implements MenuAction {
    private final LibraryService service;
    private final Dialogs dialogs;

    public RandomItemAction(LibraryService service, Dialogs dialogs) {
        this.service = service;
        this.dialogs = dialogs;
    }

    @Override
    public String label() {
        return "Retrieve Random Item";
    }

    @Override
    public void execute() {
        dialogs.askType().ifPresent(type ->
                service.random(type).ifPresentOrElse(
                        item -> dialogs.show(ItemDisplay.describe(item)),
                        () -> dialogs.show("No items found.")));
    }
}