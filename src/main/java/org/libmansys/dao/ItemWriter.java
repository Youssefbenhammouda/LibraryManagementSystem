package org.libmansys.dao;

import org.libmansys.model.Item;

import java.util.Date;

/** Creates, updates and deletes stored items of one type. Update methods return false when no row matched the id. */
public interface ItemWriter<T extends Item> {
    void create(T item);

    boolean updateName(int id, String name);

    boolean updateId(int id, int newId);

    boolean updatePrice(int id, double price);

    boolean updateGenre(int id, String genre);

    boolean updateYear(int id, Date year);

    boolean updateMaker(int id, String maker);

    boolean deleteById(int id);
}
