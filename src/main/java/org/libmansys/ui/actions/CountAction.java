package org.libmansys.ui.actions;

import org.libmansys.service.LibraryService;
import org.libmansys.ui.Dialogs;
import org.libmansys.ui.MenuAction;

/** Shows how many items of one type are stored. */
public class CountAction implements MenuAction {
    private final LibraryService service;
    private final Dialogs dialogs;

    public CountAction(LibraryService service, Dialogs dialogs) {
        this.service = service;
        this.dialogs = dialogs;
    }

    @Override
    public String label() {
        return "Retrieve Item count";
    }

    @Override
    public void execute() {
        dialogs.askType().ifPresent(type ->
                dialogs.show(type.label() + " count: " + service.count(type)));
    }
}