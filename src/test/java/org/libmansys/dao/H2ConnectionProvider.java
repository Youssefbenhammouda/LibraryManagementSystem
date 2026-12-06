package org.libmansys.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Connections to an in-memory H2 database in MySQL mode, for the integration tests.
 * The database lives as long as the JVM, so the schema is created once and the
 * tables are emptied between tests.
 */
class H2ConnectionProvider implements ConnectionProvider {

    private static final String URL = "jdbc:h2:mem:libmansys;MODE=MySQL;DB_CLOSE_DELAY=-1";

    @Override
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    /** Runs src/main/resources/schema.sql, the same file used to set up the real database. */
    void createSchema() throws SQLException {
        execute("RUNSCRIPT FROM 'classpath:schema.sql'");
    }

    void clearTables() throws SQLException {
        execute("DELETE FROM rent", "DELETE FROM books", "DELETE FROM cds", "DELETE FROM dvds");
    }

    int countRentals(int itemId) throws SQLException {
        try (Connection connection = getConnection();
             Statement statement = connection.createStatement();
             var rows = statement.executeQuery("SELECT COUNT(*) FROM rent WHERE ItemID = " + itemId)) {
            rows.next();
            return rows.getInt(1);
        }
    }

    private void execute(String... sql) throws SQLException {
        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {
            for (String s : sql) {
                statement.execute(s);
            }
        }
    }
}
