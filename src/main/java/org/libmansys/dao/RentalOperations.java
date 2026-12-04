package org.libmansys.dao;

/** Renting and returning stored items. */
public interface RentalOperations {
    boolean isRented(int id);

    /** Marks the item as rented and records the rental; false when the item is unknown or already rented. */
    boolean rent(int id, String renter);

    /** Marks the item as available again; false when the item is unknown or was not rented. */
    boolean restock(int id);
}
