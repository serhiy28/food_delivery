package com.matrokhin.spring.rest.myproject_rest.service;

import com.matrokhin.spring.rest.myproject_rest.dao.ItemDAO;
import com.matrokhin.spring.rest.myproject_rest.entity.Item;
import com.matrokhin.spring.rest.myproject_rest.json.request.ItemRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ItemServiceImpl implements ItemService{
    @Autowired
    private ItemDAO itemDAO;

    @Autowired
    private ShopService shopService;

    @Override
    @Transactional
    public List<Item> getAllItems() {
        return itemDAO.getAllItems();
    }

    @Override
    @Transactional
    public Item getById(int id) {
        return itemDAO.getById(id);
    }

    @Override
    @Transactional
    public Item save(ItemRequest itemRequest) {
        Item item = itemDAO.save(mapItemRequestToItem(itemRequest, null));
        return item;
    }

    @Override
    public Item update(ItemRequest itemRequest, int id) {
        Item item = itemDAO.save(mapItemRequestToItem(itemRequest, getById(id)));
        return item;
    }

    @Override
    public void delete(int id) {
        itemDAO.delete(id);
    }

    @Override
    public List<Item> getAllItemsWithShopId(int shopId) {
        return itemDAO.getAllItemsWithShopId(shopId);
    }

    private Item mapItemRequestToItem(ItemRequest itemRequest, Item item) {
        if (item == null) {
            item = new Item();
        }
        item.setName(itemRequest.getName());
        item.setPrice(itemRequest.getPrice());
        item.setAmount(itemRequest.getAmount());
        item.setShop(shopService.getById(itemRequest.getShopId()));


        return item;
    }
}
