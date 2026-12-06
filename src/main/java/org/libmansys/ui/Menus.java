package org.libmansys.ui;

import org.libmansys.service.LibraryService;
import org.libmansys.ui.actions.*;

import java.util.List;

/** Builds the menu content from the service and the dialogs. */
public final class Menus {
    private Menus() {
    }

    public static List<MenuSection> build(LibraryService service, Dialogs dialogs) {
        return List.of(
                new MenuSection("Read", List.of(
                        new ListNamesAction(service, dialogs),
                        new FindByMakerAction(service, dialogs),
                        new FindByIdAction(service, dialogs),
                        new ListByYearAction(service, dialogs, false),
                        new ListByYearAction(service, dialogs, true),
                        new ListAlphabeticalAction(service, dialogs),
                        new CountAction(service, dialogs),
                        new RandomItemAction(service, dialogs),
                        new LatestItemAction(service, dialogs))),
                new MenuSection("Write", List.of(
                        new UpdateFieldAction<>("Change Item Name", service, dialogs, "New name:",
                                Dialogs::askText, LibraryService::rename),
                        new UpdateFieldAction<>("Change Item ID", service, dialogs, "New id:",
                                (d, p) -> d.askInt(p).stream().boxed().findFirst(), LibraryService::changeId),
                        new UpdateFieldAction<>("Change Item Price", service, dialogs, "New price:",
                                Dialogs::askDouble, LibraryService::changePrice),
                        new UpdateFieldAction<>("Change Item Genre", service, dialogs, "New genre:",
                                Dialogs::askText, LibraryService::changeGenre),
                        new UpdateFieldAction<>("Change Item Date", service, dialogs, "New date",
                                Dialogs::askDate, LibraryService::changeYear),
                        new UpdateFieldAction<>("Change Item Maker", service, dialogs, "New maker:",
                                Dialogs::askText, LibraryService::changeMaker))),
                new MenuSection("Delete", List.of(new DeleteItemAction(service, dialogs))),
                new MenuSection("Rent", List.of(
                        new RentAction(service, dialogs),
                        new RestockAction(service, dialogs))),
                new MenuSection("Create", List.of(new CreateItemAction(service, dialogs))),
                new MenuSection("Exit", List.of(new ExitAction())));
    }
}