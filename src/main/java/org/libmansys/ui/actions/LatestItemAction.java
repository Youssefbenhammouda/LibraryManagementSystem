package org.libmansys.ui.actions;

import org.libmansys.service.LibraryService;
import org.libmansys.ui.Dialogs;
import org.libmansys.ui.MenuAction;

/** Shows the most recent item of one type. */
public class LatestItemAction implements MenuAction {
    private final LibraryService service;
    private final Dialogs dialogs;

    public LatestItemAction(LibraryService service, Dialogs dialogs) {
        this.service = service;
        this.dialogs = dialogs;
    }

    @Override
    public String label() {
        return "Retrieve Latest Item";
    }

    @Override
    public void execute() {
        dialogs.askType().ifPresent(type ->
                service.latest(type).ifPresentOrElse(
                        item -> dialogs.show(ItemDisplay.describe(item)),
                        () -> dialogs.show("No items found.")));
    }
}