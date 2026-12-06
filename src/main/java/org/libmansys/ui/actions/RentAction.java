package org.libmansys.ui.actions;

import org.libmansys.service.LibraryService;
import org.libmansys.ui.Dialogs;
import org.libmansys.ui.MenuAction;

/** Rents an item to someone. */
public class RentAction implements MenuAction {
    private final LibraryService service;
    private final Dialogs dialogs;

    public RentAction(LibraryService service, Dialogs dialogs) {
        this.service = service;
        this.dialogs = dialogs;
    }

    @Override
    public String label() {
        return "Rent Item";
    }

    @Override
    public void execute() {
        dialogs.askType().ifPresent(type ->
                dialogs.askInt("Item id:").ifPresent(id ->
                        dialogs.askText("Renter name:").ifPresent(renter -> {
                            if (service.rent(type, id, renter)) {
                                dialogs.show("Rented.");
                            } else {
                                dialogs.show("Item not found or already rented.");
                            }
                        })));
    }
}