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
    private final ItemRepository<Book> books;
    private final ItemRepository<CD> cds;
    private final ItemRepository<DVD> dvds;

    public LibraryService(ItemRepository<Book> books, ItemRepository<CD> cds, ItemRepository<DVD> dvds) {
        this.books = books;
        this.cds = cds;
        this.dvds = dvds;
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

    public boolean rename(ItemType type, int id, String name) {
        return repo(type).updateName(id, name);
    }

    public boolean changeId(ItemType type, int id, int newId) {
        return repo(type).updateId(id, newId);
    }

    public boolean changePrice(ItemType type, int id, double price) {
        return repo(type).updatePrice(id, price);
    }

    public boolean changeGenre(ItemType type, int id, String genre) {
        return repo(type).updateGenre(id, genre);
    }

    public boolean changeYear(ItemType type, int id, Date year) {
        return repo(type).updateYear(id, year);
    }

    public boolean changeMaker(ItemType type, int id, String maker) {
        return repo(type).updateMaker(id, maker);
    }

    public boolean delete(ItemType type, int id) {
        return repo(type).deleteById(id);
    }

    public boolean rent(ItemType type, int id, String renter) {
        return repo(type).rent(id, renter);
    }

    public boolean restock(ItemType type, int id) {
        return repo(type).restock(id);
    }

    public boolean isRented(ItemType type, int id) {
        return repo(type).isRented(id);
    }

    /** Typed create methods, so the caller never needs an unchecked cast. */
    public void createBook(Book book) {
        books.create(book);
    }

    public void createCd(CD cd) {
        cds.create(cd);
    }

    public void createDvd(DVD dvd) {
        dvds.create(dvd);
    }
}