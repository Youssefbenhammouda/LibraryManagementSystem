package org.libmansys.dao;

import org.libmansys.model.Item;

import java.util.List;
import java.util.Optional;

/** Read-only access to the stored items of one type. */
public interface ItemReader<T extends Item> {
    List<T> findAll();

    List<String> findAllNames();

    List<T> findByMaker(String maker);

    Optional<T> findById(int id);
}
