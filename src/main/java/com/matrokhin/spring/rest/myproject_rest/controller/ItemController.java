package com.matrokhin.spring.rest.myproject_rest.controller;

import com.matrokhin.spring.rest.myproject_rest.entity.Item;
import com.matrokhin.spring.rest.myproject_rest.json.request.ItemRequest;
import com.matrokhin.spring.rest.myproject_rest.json.response.ItemResponse;
import com.matrokhin.spring.rest.myproject_rest.service.ItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ItemController {

    @Autowired
    private ItemService itemService;

    @GetMapping("/items")
    public List<Item> getAllItems() {
        return itemService.getAllItems();
    }

    @GetMapping("/items/{id}")
    public ItemResponse getById(@PathVariable("id") int id) {
        return new ItemResponse(itemService.getById(id));
    }

    @PostMapping("/items")
    public ItemResponse save(@RequestBody ItemRequest itemRequest) {
      return new ItemResponse(itemService.save(itemRequest));
    }

    @PutMapping("/items/{id}")
    public ItemResponse update(@RequestBody ItemRequest itemRequest, @PathVariable("id") int id) {
        return new ItemResponse(itemService.update(itemRequest, id));
    }

    @DeleteMapping("/items/{id}")
    public void delete(@PathVariable("id") int id) {
        itemService.delete(id);
    }

    @GetMapping("/items/shop/{shopId}")
    public List<Item> getAllItemsWithShopId(@PathVariable("shopId") int shopId) {
        return itemService.getAllItemsWithShopId(shopId);
    }
}
