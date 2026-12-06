package org.libmansys.ui.actions;

import org.libmansys.service.LibraryService;
import org.libmansys.ui.Dialogs;
import org.libmansys.ui.MenuAction;

/** Lists the items of one type sorted by year. */
public class ListByYearAction implements MenuAction {
    private final LibraryService service;
    private final Dialogs dialogs;
    private final boolean ascending;

    public ListByYearAction(LibraryService service, Dialogs dialogs, boolean ascending) {
        this.service = service;
        this.dialogs = dialogs;
        this.ascending = ascending;
    }

    @Override
    public String label() {
        return ascending ? "Retrieve Items in Ascending Order" : "Retrieve Items in Descending Order";
    }

    @Override
    public void execute() {
        dialogs.askType().ifPresent(type ->
                ItemDisplay.showItems(dialogs, label(), service.sortedByYear(type, ascending)));
    }
}