package org.libmansys.dao;

import org.libmansys.model.Item;

import java.util.ArrayList;

public interface DeleteCommands<T extends Item> {
    boolean removeValue(ArrayList<T> itemList, int ID);
}