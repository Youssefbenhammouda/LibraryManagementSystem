package org.libmansys.dao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.libmansys.model.Book;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JdbcBookRepositoryBindingTest {

    @Mock ConnectionProvider connections;
    @Mock Connection connection;
    @Mock PreparedStatement statement;
    @Mock ResultSet row;

    private JdbcBookRepository repository;

    @BeforeEach
    void setUp() throws SQLException {
        when(connections.getConnection()).thenReturn(connection);
        when(connection.prepareStatement(anyString())).thenReturn(statement);
        repository = new JdbcBookRepository(connections);
    }

    @Test
    void updateNameBindsTheValueAndTheIdAndReportsSuccess() throws SQLException {
        when(statement.executeUpdate()).thenReturn(1);

        boolean updated = repository.updateName(7, "Dune");

        assertTrue(updated);
        verify(connection).prepareStatement("UPDATE books SET title = ? WHERE id = ?");
        verify(statement).setString(1, "Dune");
        verify(statement).setInt(2, 7);
    }

    @Test
    void updateNameReportsFailureWhenNoRowMatched() throws SQLException {
        when(statement.executeUpdate()).thenReturn(0);

        assertFalse(repository.updateName(99, "Dune"));
    }

    @Test
    void findByIdMapsTheRowIntoABook() throws SQLException {
        Date published = Date.valueOf("1965-08-01");
        when(statement.executeQuery()).thenReturn(row);
        when(row.next()).thenReturn(true, false);
        when(row.getString("title")).thenReturn("Dune");
        when(row.getInt("id")).thenReturn(7);
        when(row.getDouble("price")).thenReturn(20.0);
        when(row.getString("author")).thenReturn("Frank Herbert");
        when(row.getString("isbn")).thenReturn("9780441013593");
        when(row.getDate("publication_date")).thenReturn(published);
        when(row.getString("genre")).thenReturn("Sci-Fi");

        Optional<Book> found = repository.findById(7);

        assertTrue(found.isPresent());
        Book book = found.get();
        assertAll(
                () -> assertEquals("Dune", book.getItemName()),
                () -> assertEquals(7, book.getItemID()),
                () -> assertEquals(20.0, book.getItemCost()),
                () -> assertEquals("Frank Herbert", book.getAuthor()),
                () -> assertEquals("9780441013593", book.getIsbn()),
                () -> assertEquals(published, book.getYear()),
                () -> assertEquals("Sci-Fi", book.getGenre())
        );
        verify(statement).setInt(1, 7);
    }

    @Test
    void findByIdIsEmptyWhenNoRowMatched() throws SQLException {
        when(statement.executeQuery()).thenReturn(row);
        when(row.next()).thenReturn(false);

        assertEquals(Optional.empty(), repository.findById(99));
    }

    @Test
    void databaseFailureSurfacesAsDataAccessException() throws SQLException {
        when(statement.executeQuery()).thenThrow(new SQLException("connection lost"));

        DataAccessException e = assertThrows(DataAccessException.class, () -> repository.findAll());

        assertInstanceOf(SQLException.class, e.getCause());
    }

    @Test
    void everyCallClosesItsConnection() throws SQLException {
        when(statement.executeUpdate()).thenReturn(1);

        repository.deleteById(7);

        verify(connection).close();
        verify(statement).close();
    }
}
