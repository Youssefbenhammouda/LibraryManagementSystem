package org.libmansys.service;

import org.libmansys.dao.ItemRepository;
import org.libmansys.model.Book;
import org.libmansys.model.CD;
import org.libmansys.model.DVD;
import org.libmansys.model.Item;
import org.libmansys.model.ItemType;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Single entry point for the UI to the three item repositories. */
public class LibraryService {
    private final Map<ItemType, ItemRepository<? extends Item>> repositories = new EnumMap<>(ItemType.class);

    public LibraryService(ItemRepository<Book> books, ItemRepository<CD> cds, ItemRepository<DVD> dvds) {
        repositories.put(ItemType.BOOK, books);
        repositories.put(ItemType.CD, cds);
        repositories.put(ItemType.DVD, dvds);
    }

    /** Picks the repository for a type, replaces the old if/else on the item type. */
    private ItemRepository<? extends Item> repo(ItemType type) {
        return repositories.get(type);
    }

    public List<String> allNames(ItemType type) {
        return repo(type).findAllNames();
    }

    public List<? extends Item> byMaker(ItemType type, String maker) {
        return repo(type).findByMaker(maker);
    }

    public Optional<? extends Item> byId(ItemType type, int id) {
        return repo(type).findById(id);
    }

    public int count(ItemType type) {
        return repo(type).findAll().size();
    }
}