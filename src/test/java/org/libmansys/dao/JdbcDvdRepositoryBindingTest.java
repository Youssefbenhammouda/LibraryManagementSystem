package org.libmansys.dao;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.libmansys.model.DVD;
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
class JdbcDvdRepositoryBindingTest {

    @Mock ConnectionProvider connections;
    @Mock Connection connection;
    @Mock PreparedStatement statement;
    @Mock ResultSet row;

    private JdbcDvdRepository repository;

    @BeforeEach
    void setUp() throws SQLException {
        when(connections.getConnection()).thenReturn(connection);
        when(connection.prepareStatement(anyString())).thenReturn(statement);
        repository = new JdbcDvdRepository(connections);
    }

    @Test
    void findByIdMapsTheRowIntoADvd() throws SQLException {
        Date released = Date.valueOf("2010-07-16");
        when(statement.executeQuery()).thenReturn(row);
        when(row.next()).thenReturn(true, false);
        when(row.getString("title")).thenReturn("Inception");
        when(row.getInt("id")).thenReturn(3);
        when(row.getDouble("price")).thenReturn(15.0);
        when(row.getString("director")).thenReturn("Christopher Nolan");
        when(row.getDate("release_date")).thenReturn(released);
        when(row.getString("genre")).thenReturn("Thriller");

        Optional<DVD> found = repository.findById(3);

        assertTrue(found.isPresent());
        DVD dvd = found.get();
        assertAll(
                () -> assertEquals("Inception", dvd.getItemName()),
                () -> assertEquals(3, dvd.getItemID()),
                () -> assertEquals(15.0, dvd.getItemCost()),
                () -> assertEquals("Christopher Nolan", dvd.getMaker()),
                () -> assertEquals(released, dvd.getYear()),
                () -> assertEquals("Thriller", dvd.getGenre())
        );
    }

    @Test
    void updateMakerTargetsTheDirectorColumn() throws SQLException {
        when(statement.executeUpdate()).thenReturn(1);

        assertTrue(repository.updateMaker(3, "Denis Villeneuve"));

        verify(connection).prepareStatement("UPDATE dvds SET director = ? WHERE id = ?");
        verify(statement).setString(1, "Denis Villeneuve");
        verify(statement).setInt(2, 3);
    }
}
