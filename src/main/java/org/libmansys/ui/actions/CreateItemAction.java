package org.libmansys.ui.actions;

import org.libmansys.model.Book;
import org.libmansys.model.CD;
import org.libmansys.model.DVD;
import org.libmansys.model.ItemType;
import org.libmansys.service.LibraryService;
import org.libmansys.ui.Dialogs;
import org.libmansys.ui.MenuAction;

import java.util.Date;
import java.util.Optional;
import java.util.OptionalInt;

/** Asks for the fields of a new item and stores it. Cancelling any dialog stops the creation. */
public class CreateItemAction implements MenuAction {
    private final LibraryService service;
    private final Dialogs dialogs;

    public CreateItemAction(LibraryService service, Dialogs dialogs) {
        this.service = service;
        this.dialogs = dialogs;
    }

    @Override
    public String label() {
        return "Create Item";
    }

    @Override
    public void execute() {
        Optional<ItemType> type = dialogs.askType();
        Optional<String> name = dialogs.askText("Title:");
        OptionalInt id = dialogs.askInt("Id:");
        Optional<Double> price = dialogs.askDouble("Price:");
        Optional<String> maker = dialogs.askText("Author, artist or director:");
        Optional<Date> year = dialogs.askDate("Publication date");
        Optional<String> genre = dialogs.askText("Genre:");
        if (type.isEmpty() || name.isEmpty() || id.isEmpty() || price.isEmpty()
                || maker.isEmpty() || year.isEmpty() || genre.isEmpty()) {
            return;
        }
        switch (type.get()) {
            case BOOK -> dialogs.askText("ISBN:").ifPresent(isbn ->
                    service.createBook(new Book(name.get(), id.getAsInt(), price.get(), maker.get(),
                            isbn, year.get(), genre.get())));
            case CD -> service.createCd(new CD(name.get(), id.getAsInt(), price.get(), maker.get(),
                    year.get(), genre.get()));
            case DVD -> service.createDvd(new DVD(name.get(), id.getAsInt(), price.get(), maker.get(),
                    year.get(), genre.get()));
        }
        dialogs.show("Item added.");
    }
}