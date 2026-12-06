package org.libmansys.ui.actions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.libmansys.model.ItemType;
import org.libmansys.service.LibraryService;
import org.libmansys.ui.Dialogs;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class UpdateFieldActionTest {
    private LibraryService service;
    private StubDialogs dialogs;
    private UpdateFieldAction<String> rename;

    @BeforeEach
    void setUp() {
        service = mock(LibraryService.class);
        dialogs = new StubDialogs();
        dialogs.text = "Dune";
        rename = new UpdateFieldAction<>("Change name", service, dialogs, "New name:",
                Dialogs::askText, LibraryService::rename);
    }

    @Test
    void callsTheServiceWithTheAnswers() {
        when(service.rename(ItemType.BOOK, 7, "Dune")).thenReturn(true);

        rename.execute();

        verify(service).rename(ItemType.BOOK, 7, "Dune");
        assertEquals(List.of("Updated."), dialogs.messages);
    }

    @Test
    void unknownIdShowsAMessage() {
        when(service.rename(ItemType.BOOK, 7, "Dune")).thenReturn(false);

        rename.execute();

        assertEquals(List.of("No item with id 7"), dialogs.messages);
    }
}