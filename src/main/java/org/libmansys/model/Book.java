package org.libmansys.model;

import java.util.Date;

public class Book extends Item {
    private String author;
    private String isbn;

    public Book(String itemName, int itemID, double itemCost, String author, String isbn, Date year, String genre) {
        super(itemName, itemID, itemCost, year, genre);
        this.author = author;
        this.isbn = isbn;
    }

    @Override
    public String getMaker() {
        return author;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }
}
