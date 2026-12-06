package org.libmansys.ui.actions;

import org.libmansys.service.LibraryService;
import org.libmansys.ui.Dialogs;
import org.libmansys.ui.MenuAction;

/** Lists the items of one type in alphabetical order. */
public class ListAlphabeticalAction implements MenuAction {
    private final LibraryService service;
    private final Dialogs dialogs;

    public ListAlphabeticalAction(LibraryService service, Dialogs dialogs) {
        this.service = service;
        this.dialogs = dialogs;
    }

    @Override
    public String label() {
        return "Retrieve Items in Alphabetical Order";
    }

    @Override
    public void execute() {
        dialogs.askType().ifPresent(type ->
                ItemDisplay.showItems(dialogs, label(), service.alphabetical(type)));
    }
}