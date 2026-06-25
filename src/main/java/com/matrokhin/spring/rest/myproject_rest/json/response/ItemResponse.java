package com.matrokhin.spring.rest.myproject_rest.json.response;

import com.matrokhin.spring.rest.myproject_rest.entity.Item;
import com.matrokhin.spring.rest.myproject_rest.entity.Shop;
import com.matrokhin.spring.rest.myproject_rest.json.request.ItemRequest;

public class ItemResponse {

    private int id;
    private String name;
    private double price;
    private int amount;
    private int shopId;


    public ItemResponse(Item item) {
        this.id = item.getId();
        this.name = item.getName();
        this.price = item.getPrice();
        this.amount = item.getAmount();
        this.shopId = item.getShop().getId();
    }


    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getAmount() {
        return amount;
    }



    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public int getShopId() {
        return shopId;
    }

    public void setShopId(int shopId) {
        this.shopId = shopId;
    }
}
