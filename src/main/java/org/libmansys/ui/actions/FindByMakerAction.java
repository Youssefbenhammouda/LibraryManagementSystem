package org.libmansys.ui.actions;

import org.libmansys.service.LibraryService;
import org.libmansys.ui.Dialogs;
import org.libmansys.ui.MenuAction;

/** Searches the items of one type by author, artist or director. */
public class FindByMakerAction implements MenuAction {
    private final LibraryService service;
    private final Dialogs dialogs;

    public FindByMakerAction(LibraryService service, Dialogs dialogs) {
        this.service = service;
        this.dialogs = dialogs;
    }

    @Override
    public String label() {
        return "Retrieve Items Based on Maker";
    }

    @Override
    public void execute() {
        dialogs.askType().ifPresent(type ->
                dialogs.askText("Author, artist or director:").ifPresent(maker ->
                        ItemDisplay.showItems(dialogs, "Results", service.byMaker(type, maker))));
    }
}