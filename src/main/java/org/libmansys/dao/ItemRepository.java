package org.libmansys.dao;

import org.libmansys.model.Item;

/** Full persistence contract for one item type. */
public interface ItemRepository<T extends Item> extends ItemReader<T>, ItemWriter<T>, RentalOperations {
}
