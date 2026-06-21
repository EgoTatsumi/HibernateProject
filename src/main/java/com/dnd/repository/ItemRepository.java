package com.dnd.repository;

import com.dnd.entity.Item;

public class ItemRepository extends GenericRepository<Item, Integer> {
    public ItemRepository() {
        super(Item.class);
    }
}