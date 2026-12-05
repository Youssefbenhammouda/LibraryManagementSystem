package org.libmansys.service;

import org.libmansys.dao.ItemRepository;
import org.libmansys.model.Item;

import java.util.*;

/** Test double: keeps the items in a list instead of a database. */
class InMemoryItemRepository<T extends Item> implements ItemRepository<T> {
    private final List<T> items = new ArrayList<>();
    private final Set<Integer> rented = new HashSet<>();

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

    @Override
    public boolean updateName(int id, String name) {
        Optional<T> item = findById(id);
        item.ifPresent(i -> i.setItemName(name));
        return item.isPresent();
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
        rented.remove(id);
        return items.removeIf(i -> i.getItemID() == id);
    }

    @Override
    public boolean isRented(int id) {
        return rented.contains(id);
    }

    @Override
    public boolean rent(int id, String renter) {
        return findById(id).isPresent() && rented.add(id);
    }

    @Override
    public boolean restock(int id) {
        return rented.remove(id);
    }
}