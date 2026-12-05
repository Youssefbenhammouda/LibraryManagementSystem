package org.libmansys.dao;

import org.libmansys.model.Book;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class JdbcBookRepository extends AbstractJdbcItemRepository<Book> {

    public JdbcBookRepository(ConnectionProvider connections) {
        super(connections);
    }

    @Override
    protected String table() {
        return "books";
    }

    @Override
    protected String makerColumn() {
        return "author";
    }

    @Override
    protected String dateColumn() {
        return "publication_date";
    }

    @Override
    protected String insertSql() {
        return "INSERT INTO books (title, id, price, author, isbn, publication_date, genre, isRented) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, 0)";
    }

    @Override
    protected void bindInsert(PreparedStatement statement, Book book) throws SQLException {
        statement.setString(1, book.getItemName());
        statement.setInt(2, book.getItemID());
        statement.setDouble(3, book.getItemCost());
        statement.setString(4, book.getAuthor());
        statement.setString(5, book.getIsbn());
        statement.setDate(6, new java.sql.Date(book.getYear().getTime()));
        statement.setString(7, book.getGenre());
    }

    @Override
    protected Book mapRow(ResultSet row) throws SQLException {
        return new Book(
                row.getString("title"),
                row.getInt("id"),
                row.getDouble("price"),
                row.getString("author"),
                row.getString("isbn"),
                row.getDate("publication_date"),
                row.getString("genre"));
    }

    public List<Book> findByIsbn(String isbn) {
        return query("SELECT * FROM books WHERE isbn = ?", statement -> statement.setString(1, isbn));
    }

    public boolean updateIsbn(int id, String isbn) {
        return updateColumn("isbn", id, statement -> statement.setString(1, isbn));
    }
}
