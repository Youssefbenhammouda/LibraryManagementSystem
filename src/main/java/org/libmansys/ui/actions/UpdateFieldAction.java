package org.libmansys.ui.actions;

import org.libmansys.model.ItemType;
import org.libmansys.service.LibraryService;
import org.libmansys.ui.Dialogs;
import org.libmansys.ui.MenuAction;

import java.util.Optional;
import java.util.function.BiFunction;

/** Changes one field of an item. What differs between the fields is passed in. */
public class UpdateFieldAction<T> implements MenuAction {

    /** One change method of the service. */
    public interface Change<T> {
        boolean apply(LibraryService service, ItemType type, int id, T value);
    }

    private final String label;
    private final LibraryService service;
    private final Dialogs dialogs;
    private final String prompt;
    private final BiFunction<Dialogs, String, Optional<T>> ask;
    private final Change<T> change;

    public UpdateFieldAction(String label, LibraryService service, Dialogs dialogs, String prompt,
                             BiFunction<Dialogs, String, Optional<T>> ask, Change<T> change) {
        this.label = label;
        this.service = service;
        this.dialogs = dialogs;
        this.prompt = prompt;
        this.ask = ask;
        this.change = change;
    }

    @Override
    public String label() {
        return label;
    }

    @Override
    public void execute() {
        dialogs.askType().ifPresent(type ->
                dialogs.askInt("Item id:").ifPresent(id ->
                        ask.apply(dialogs, prompt).ifPresent(value -> {
                            if (change.apply(service, type, id, value)) {
                                dialogs.show("Updated.");
                            } else {
                                dialogs.show("No item with id " + id);
                            }
                        })));
    }
}