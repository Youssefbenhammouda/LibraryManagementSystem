package org.libmansys.service;

import org.libmansys.dao.ItemRepository;
import org.libmansys.model.Item;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

/** Test double: keeps the items in a list instead of a database. */
class InMemoryItemRepository<T extends Item> implements ItemRepository<T> {
    private final List<T> items = new ArrayList<>();

    @Override
    public List<T> findAll() {
        return new ArrayList<>(items);
    }

    @Override
    public List<String> findAllNames() {
        return items.stream().map(Item::getItemName).toList();
    }

    @Override
    public List<T> findByMaker(String maker) {
        return items.stream().filter(i -> i.getMaker().equalsIgnoreCase(maker)).toList();
    }

    @Override
    public Optional<T> findById(int id) {
        return items.stream().filter(i -> i.getItemID() == id).findFirst();
    }

    @Override
    public void create(T item) {
        items.add(item);
    }

    // The methods below are not needed yet, they are filled in with the write operations.

    @Override
    public boolean updateName(int id, String name) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean updateId(int id, int newId) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean updatePrice(int id, double price) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean updateGenre(int id, String genre) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean updateYear(int id, Date year) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean updateMaker(int id, String maker) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean deleteById(int id) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean isRented(int id) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean rent(int id, String renter) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean restock(int id) {
        throw new UnsupportedOperationException();
    }
}