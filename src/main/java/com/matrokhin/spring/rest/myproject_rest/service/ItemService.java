package com.matrokhin.spring.rest.myproject_rest.service;

import com.matrokhin.spring.rest.myproject_rest.entity.Item;
import com.matrokhin.spring.rest.myproject_rest.json.request.ItemRequest;

import java.util.List;

public interface ItemService {

    public List<Item> getAllItems();

    public Item getById(int id);

    public Item save(ItemRequest itemRequest);

    public Item update(ItemRequest itemRequest, int id);

    public void delete(int id);

    public List<Item> getAllItemsWithShopId(int shopId);

}
