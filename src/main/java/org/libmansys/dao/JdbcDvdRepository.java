package org.libmansys.dao;

import org.libmansys.model.DVD;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JdbcDvdRepository extends AbstractJdbcItemRepository<DVD> {

    public JdbcDvdRepository(ConnectionProvider connections) {
        super(connections);
    }

    @Override
    protected String table() {
        return "dvds";
    }

    @Override
    protected String makerColumn() {
        return "director";
    }

    @Override
    protected String dateColumn() {
        return "release_date";
    }

    @Override
    protected String insertSql() {
        return "INSERT INTO dvds (title, id, price, director, release_date, genre, isRented) "
                + "VALUES (?, ?, ?, ?, ?, ?, 0)";
    }

    @Override
    protected void bindInsert(PreparedStatement statement, DVD dvd) throws SQLException {
        statement.setString(1, dvd.getItemName());
        statement.setInt(2, dvd.getItemID());
        statement.setDouble(3, dvd.getItemCost());
        statement.setString(4, dvd.getDirector());
        statement.setDate(5, new java.sql.Date(dvd.getYear().getTime()));
        statement.setString(6, dvd.getGenre());
    }

    @Override
    protected DVD mapRow(ResultSet row) throws SQLException {
        return new DVD(
                row.getString("title"),
                row.getInt("id"),
                row.getDouble("price"),
                row.getString("director"),
                row.getDate("release_date"),
                row.getString("genre"));
    }
}
