package org.libmansys.dao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.libmansys.model.CD;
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
class JdbcCdRepositoryBindingTest {

    @Mock ConnectionProvider connections;
    @Mock Connection connection;
    @Mock PreparedStatement statement;
    @Mock ResultSet row;

    private JdbcCdRepository repository;

    @BeforeEach
    void setUp() throws SQLException {
        when(connections.getConnection()).thenReturn(connection);
        when(connection.prepareStatement(anyString())).thenReturn(statement);
        repository = new JdbcCdRepository(connections);
    }

    @Test
    void findByIdMapsTheRowIntoACd() throws SQLException {
        Date released = Date.valueOf("1982-11-30");
        when(statement.executeQuery()).thenReturn(row);
        when(row.next()).thenReturn(true, false);
        when(row.getString("title")).thenReturn("Thriller");
        when(row.getInt("id")).thenReturn(2);
        when(row.getDouble("price")).thenReturn(12.5);
        when(row.getString("artist")).thenReturn("Michael Jackson");
        when(row.getDate("publication_date")).thenReturn(released);
        when(row.getString("genre")).thenReturn("Pop");

        Optional<CD> found = repository.findById(2);

        assertTrue(found.isPresent());
        CD cd = found.get();
        assertAll(
                () -> assertEquals("Thriller", cd.getItemName()),
                () -> assertEquals(2, cd.getItemID()),
                () -> assertEquals(12.5, cd.getItemCost()),
                () -> assertEquals("Michael Jackson", cd.getArtist()),
                () -> assertEquals(released, cd.getYear()),
                () -> assertEquals("Pop", cd.getGenre())
        );
    }

    @Test
    void updateMakerTargetsTheArtistColumn() throws SQLException {
        when(statement.executeUpdate()).thenReturn(1);

        assertTrue(repository.updateMaker(2, "Prince"));

        verify(connection).prepareStatement("UPDATE cds SET artist = ? WHERE id = ?");
        verify(statement).setString(1, "Prince");
        verify(statement).setInt(2, 2);
    }
}
