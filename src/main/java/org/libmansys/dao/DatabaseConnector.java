package org.libmansys.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnector implements ConnectionProvider {
    private final DatabaseConfig config;

    public DatabaseConnector(DatabaseConfig config) {
        this.config = config;
    }

    @Override
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(config.url(), config.user(), config.password());
    }

    /** Used by the legacy DAO classes until they are replaced. */
    public static Connection connect() {
        try {
            return new DatabaseConnector(DatabaseConfig.getInstance()).getConnection();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
