package org.libmansys.service;

import org.libmansys.dao.ItemRepository;
import org.libmansys.model.Book;
import org.libmansys.model.CD;
import org.libmansys.model.DVD;
import org.libmansys.model.Item;
import org.libmansys.model.ItemType;

import java.util.*;

/** Single entry point for the UI to the three item repositories. */
public class LibraryService {
    private final Map<ItemType, ItemRepository<? extends Item>> repositories = new EnumMap<>(ItemType.class);
    private static final Comparator<Item> BY_YEAR = Comparator.comparing(Item::getYear);
    private final Random random = new Random();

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

    public List<? extends Item> sortedByYear(ItemType type, boolean ascending) {
        return sorted(type, ascending ? BY_YEAR : BY_YEAR.reversed());
    }

    public List<? extends Item> alphabetical(ItemType type) {
        return sorted(type, Comparator.comparing(Item::getItemName, String.CASE_INSENSITIVE_ORDER));
    }

    private List<? extends Item> sorted(ItemType type, Comparator<Item> order) {
        return repo(type).findAll().stream().sorted(order).toList();
    }

    public Optional<? extends Item> random(ItemType type) {
        List<? extends Item> items = repo(type).findAll();
        if (items.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(items.get(random.nextInt(items.size())));
    }

    public Optional<? extends Item> latest(ItemType type) {
        return repo(type).findAll().stream().max(BY_YEAR);
    }
}