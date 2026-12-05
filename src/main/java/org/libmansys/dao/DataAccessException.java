package org.libmansys.dao;

/** Thrown when a database operation fails; the SQL exception is kept as the cause. */
public class DataAccessException extends RuntimeException {
    public DataAccessException(String message, Throwable cause) {
        super(message, cause);
    }
}
