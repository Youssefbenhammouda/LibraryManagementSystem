package org.libmansys.dao;

import java.sql.Connection;
import java.sql.SQLException;

/** Hands out database connections. The caller closes what it receives. */
public interface ConnectionProvider {
    Connection getConnection() throws SQLException;
}
