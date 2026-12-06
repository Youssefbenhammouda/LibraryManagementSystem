package org.libmansys.dao;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.libmansys.model.Book;

import java.sql.Date;
import java.sql.SQLException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

/** Runs the book repository against a real (in-memory) database using the project schema. */
class JdbcBookRepositoryTest {

    private static final H2ConnectionProvider database = new H2ConnectionProvider();

    private final JdbcBookRepository repository = new JdbcBookRepository(database);
    private final Book dune = new Book("Dune", 7, 20.0, "Frank Herbert", "9780441013593",
            Date.valueOf("1965-08-01"), "Sci-Fi");

    @BeforeAll
    static void createSchema() throws SQLException {
        database.createSchema();
    }

    @BeforeEach
    void clearTables() throws SQLException {
        database.clearTables();
    }

    @Test
    void createdBookIsReadBackWithEveryField() {
        repository.create(dune);

        Optional<Book> found = repository.findById(7);

        assertTrue(found.isPresent());
        Book book = found.get();
        assertAll(
                () -> assertEquals("Dune", book.getItemName()),
                () -> assertEquals(7, book.getItemID()),
                () -> assertEquals(20.0, book.getItemCost()),
                () -> assertEquals("Frank Herbert", book.getAuthor()),
                () -> assertEquals("9780441013593", book.getIsbn()),
                () -> assertEquals(Date.valueOf("1965-08-01"), book.getYear()),
                () -> assertEquals("Sci-Fi", book.getGenre())
        );
    }

    @Test
    void findByIdIsEmptyForAnUnknownId() {
        assertEquals(Optional.empty(), repository.findById(99));
    }

    @Test
    void updatePriceKeepsTheDecimals() {
        repository.create(dune);

        assertTrue(repository.updatePrice(7, 9.99));

        assertEquals(9.99, repository.findById(7).orElseThrow().getItemCost());
    }

    @Test
    void findByMakerReturnsOnlyThatAuthorsBooks() {
        repository.create(dune);
        repository.create(new Book("Foundation", 8, 15.0, "Isaac Asimov", "9780553293357",
                Date.valueOf("1951-06-01"), "Sci-Fi"));

        assertEquals(1, repository.findByMaker("Frank Herbert").size());
        assertEquals("Dune", repository.findByMaker("Frank Herbert").get(0).getItemName());
    }

    @Test
    void rentFlagsTheBookAndRecordsTheRental() throws SQLException {
        repository.create(dune);

        assertTrue(repository.rent(7, "Youssef"));

        assertTrue(repository.isRented(7));
        assertEquals(1, database.countRentals(7));
    }

    @Test
    void aRentedBookCannotBeRentedAgain() throws SQLException {
        repository.create(dune);
        repository.rent(7, "Youssef");

        assertFalse(repository.rent(7, "Adam"));

        assertEquals(1, database.countRentals(7));
    }

    @Test
    void rentOfAnUnknownBookIsRefused() throws SQLException {
        assertFalse(repository.rent(99, "Youssef"));
        assertEquals(0, database.countRentals(99));
    }

    @Test
    void restockMakesTheBookAvailableAgain() {
        repository.create(dune);
        repository.rent(7, "Youssef");

        assertTrue(repository.restock(7));

        assertFalse(repository.isRented(7));
        assertFalse(repository.restock(7));
    }

    @Test
    void deleteByIdRemovesTheBook() {
        repository.create(dune);

        assertTrue(repository.deleteById(7));

        assertTrue(repository.findAll().isEmpty());
        assertFalse(repository.deleteById(7));
    }
}
