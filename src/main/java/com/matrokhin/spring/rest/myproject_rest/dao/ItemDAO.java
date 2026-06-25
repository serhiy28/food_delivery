package com.matrokhin.spring.rest.myproject_rest.dao;

import com.matrokhin.spring.rest.myproject_rest.entity.Item;

import java.util.List;

public interface ItemDAO {

    public List<Item> getAllItems();

    public Item getById(int id);
    public Item save(Item item);

    public void delete(int id);

    public List<Item> getAllItemsWithShopId(int shopId);

}
