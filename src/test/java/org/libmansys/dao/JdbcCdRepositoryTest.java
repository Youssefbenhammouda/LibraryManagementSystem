package org.libmansys.dao;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.libmansys.model.CD;

import java.sql.Date;
import java.sql.SQLException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/** Same database as the book test, to check the shared base class behaves the same for CDs. */
class JdbcCdRepositoryTest {

    private static final H2ConnectionProvider database = new H2ConnectionProvider();

    private final JdbcCdRepository repository = new JdbcCdRepository(database);
    private final CD thriller = new CD("Thriller", 2, 12.5, "Michael Jackson",
            Date.valueOf("1982-11-30"), "Pop");

    @BeforeAll
    static void createSchema() throws SQLException {
        database.createSchema();
    }

    @BeforeEach
    void clearTables() throws SQLException {
        database.clearTables();
    }

    @Test
    void createdCdIsReadBackWithEveryField() {
        repository.create(thriller);

        Optional<CD> found = repository.findById(2);

        assertTrue(found.isPresent());
        CD cd = found.get();
        assertAll(
                () -> assertEquals("Thriller", cd.getItemName()),
                () -> assertEquals(2, cd.getItemID()),
                () -> assertEquals(12.5, cd.getItemCost()),
                () -> assertEquals("Michael Jackson", cd.getArtist()),
                () -> assertEquals(Date.valueOf("1982-11-30"), cd.getYear()),
                () -> assertEquals("Pop", cd.getGenre())
        );
    }

    @Test
    void updateMakerChangesTheArtist() {
        repository.create(thriller);

        assertTrue(repository.updateMaker(2, "Prince"));

        assertEquals("Prince", repository.findById(2).orElseThrow().getArtist());
    }

    @Test
    void rentAndRestockUseTheCdTable() {
        repository.create(thriller);

        assertTrue(repository.rent(2, "Youssef"));
        assertTrue(repository.isRented(2));
        assertTrue(repository.restock(2));
        assertFalse(repository.isRented(2));
    }
}
