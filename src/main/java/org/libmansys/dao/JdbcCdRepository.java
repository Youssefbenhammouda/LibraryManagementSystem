package org.libmansys.dao;

import org.libmansys.model.CD;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JdbcCdRepository extends AbstractJdbcItemRepository<CD> {

    public JdbcCdRepository(ConnectionProvider connections) {
        super(connections);
    }

    @Override
    protected String table() {
        return "cds";
    }

    @Override
    protected String makerColumn() {
        return "artist";
    }

    @Override
    protected String dateColumn() {
        return "publication_date";
    }

    @Override
    protected String insertSql() {
        return "INSERT INTO cds (title, id, price, artist, publication_date, genre, isRented) "
                + "VALUES (?, ?, ?, ?, ?, ?, 0)";
    }

    @Override
    protected void bindInsert(PreparedStatement statement, CD cd) throws SQLException {
        statement.setString(1, cd.getItemName());
        statement.setInt(2, cd.getItemID());
        statement.setDouble(3, cd.getItemCost());
        statement.setString(4, cd.getArtist());
        statement.setDate(5, new java.sql.Date(cd.getYear().getTime()));
        statement.setString(6, cd.getGenre());
    }

    @Override
    protected CD mapRow(ResultSet row) throws SQLException {
        return new CD(
                row.getString("title"),
                row.getInt("id"),
                row.getDouble("price"),
                row.getString("artist"),
                row.getDate("publication_date"),
                row.getString("genre"));
    }
}
