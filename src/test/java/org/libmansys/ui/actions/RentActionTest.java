package org.libmansys.ui.actions;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.libmansys.model.ItemType;
import org.libmansys.service.LibraryService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

class RentActionTest {
    private LibraryService service;
    private StubDialogs dialogs;
    private RentAction action;

    @BeforeEach
    void setUp() {
        service = mock(LibraryService.class);
        dialogs = new StubDialogs();
        action = new RentAction(service, dialogs);
    }

    @Test
    void rentsTheItemForTheGivenRenter() {
        when(service.rent(ItemType.BOOK, 7, "Amina")).thenReturn(true);

        action.execute();

        verify(service).rent(ItemType.BOOK, 7, "Amina");
        assertEquals(List.of("Rented."), dialogs.messages);
    }

    @Test
    void tellsTheUserWhenTheItemCannotBeRented() {
        when(service.rent(ItemType.BOOK, 7, "Amina")).thenReturn(false);

        action.execute();

        assertEquals(List.of("Item not found or already rented."), dialogs.messages);
    }

    @Test
    void cancelledDialogDoesNotCallTheService() {
        dialogs.type = null;

        action.execute();

        verifyNoInteractions(service);
    }
}