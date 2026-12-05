package org.libmansys.dao;

import org.libmansys.model.Item;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/**
 * JDBC persistence shared by every item type. Subclasses only name their table and columns and map rows to objects.
 */
public abstract class AbstractJdbcItemRepository<T extends Item> implements ItemRepository<T> {
    private static final int RENTAL_WEEKS = 2;

    private final ConnectionProvider connections;

    protected AbstractJdbcItemRepository(ConnectionProvider connections) {
        this.connections = connections;
    }

    protected abstract String table();

    protected abstract String makerColumn();

    protected abstract String dateColumn();

    protected abstract String insertSql();

    protected abstract void bindInsert(PreparedStatement statement, T item) throws SQLException;

    protected abstract T mapRow(ResultSet row) throws SQLException;

    @Override
    public List<T> findAll() {
        return query("SELECT * FROM " + table(), statement -> { });
    }

    @Override
    public List<String> findAllNames() {
        List<String> names = new ArrayList<>();
        for (T item : findAll()) {
            names.add(item.getItemName());
        }
        return names;
    }

    @Override
    public List<T> findByMaker(String maker) {
        return query("SELECT * FROM " + table() + " WHERE " + makerColumn() + " = ?",
                statement -> statement.setString(1, maker));
    }

    @Override
    public Optional<T> findById(int id) {
        List<T> matches = query("SELECT * FROM " + table() + " WHERE id = ?",
                statement -> statement.setInt(1, id));
        return matches.isEmpty() ? Optional.empty() : Optional.of(matches.get(0));
    }

    @Override
    public void create(T item) {
        update(insertSql(), statement -> bindInsert(statement, item));
    }

    @Override
    public boolean updateName(int id, String name) {
        return updateColumn("title", id, statement -> statement.setString(1, name));
    }

    @Override
    public boolean updateId(int id, int newId) {
        return updateColumn("id", id, statement -> statement.setInt(1, newId));
    }

    @Override
    public boolean updatePrice(int id, double price) {
        return updateColumn("price", id, statement -> statement.setDouble(1, price));
    }

    @Override
    public boolean updateGenre(int id, String genre) {
        return updateColumn("genre", id, statement -> statement.setString(1, genre));
    }

    @Override
    public boolean updateYear(int id, Date year) {
        return updateColumn(dateColumn(), id, statement -> statement.setDate(1, new java.sql.Date(year.getTime())));
    }

    @Override
    public boolean updateMaker(int id, String maker) {
        return updateColumn(makerColumn(), id, statement -> statement.setString(1, maker));
    }

    @Override
    public boolean deleteById(int id) {
        return update("DELETE FROM " + table() + " WHERE id = ?", statement -> statement.setInt(1, id)) > 0;
    }

    @Override
    public boolean isRented(int id) {
        List<T> rented = query("SELECT * FROM " + table() + " WHERE id = ? AND isRented = 1",
                statement -> statement.setInt(1, id));
        return !rented.isEmpty();
    }

    @Override
    public boolean rent(int id, String renter) {
        Optional<T> item = findById(id);
        if (item.isEmpty()) {
            return false;
        }
        try (Connection connection = connections.getConnection()) {
            connection.setAutoCommit(false);
            try {
                int flagged;
                try (PreparedStatement statement = connection.prepareStatement(
                        "UPDATE " + table() + " SET isRented = 1 WHERE id = ? AND isRented = 0")) {
                    statement.setInt(1, id);
                    flagged = statement.executeUpdate();
                }
                if (flagged == 0) {
                    connection.rollback();
                    return false;
                }
                try (PreparedStatement statement = connection.prepareStatement(
                        "INSERT INTO rent (Type, ItemID, ItemName, Renter, RentDate, ReturnDate) VALUES (?, ?, ?, ?, ?, ?)")) {
                    LocalDate today = LocalDate.now();
                    statement.setString(1, item.get().getClass().getSimpleName());
                    statement.setInt(2, id);
                    statement.setString(3, item.get().getItemName());
                    statement.setString(4, renter);
                    statement.setDate(5, java.sql.Date.valueOf(today));
                    statement.setDate(6, java.sql.Date.valueOf(today.plusWeeks(RENTAL_WEEKS)));
                    statement.executeUpdate();
                }
                connection.commit();
                return true;
            } catch (SQLException e) {
                connection.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Could not rent item " + id + " from " + table(), e);
        }
    }

    @Override
    public boolean restock(int id) {
        return update("UPDATE " + table() + " SET isRented = 0 WHERE id = ? AND isRented = 1",
                statement -> statement.setInt(1, id)) > 0;
    }

    /** Binds the parameters of a prepared statement. */
    @FunctionalInterface
    protected interface Binder {
        void bind(PreparedStatement statement) throws SQLException;
    }

    protected List<T> query(String sql, Binder binder) {
        List<T> results = new ArrayList<>();
        try (Connection connection = connections.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            binder.bind(statement);
            try (ResultSet row = statement.executeQuery()) {
                while (row.next()) {
                    results.add(mapRow(row));
                }
            }
        } catch (SQLException e) {
            throw new DataAccessException("Query failed on " + table() + ": " + sql, e);
        }
        return results;
    }

    protected int update(String sql, Binder binder) {
        try (Connection connection = connections.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            binder.bind(statement);
            return statement.executeUpdate();
        } catch (SQLException e) {
            throw new DataAccessException("Update failed on " + table() + ": " + sql, e);
        }
    }

    protected boolean updateColumn(String column, int id, Binder valueBinder) {
        return update("UPDATE " + table() + " SET " + column + " = ? WHERE id = ?", statement -> {
            valueBinder.bind(statement);
            statement.setInt(2, id);
        }) > 0;
    }
}
