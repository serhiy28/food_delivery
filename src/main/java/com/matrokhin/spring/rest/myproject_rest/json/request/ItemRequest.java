package com.matrokhin.spring.rest.myproject_rest.json.request;

import com.matrokhin.spring.rest.myproject_rest.entity.Shop;

public class ItemRequest {

    private String name;
    private double price;
    private int amount;
    private int shopId;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getAmount() {
        return amount;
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
