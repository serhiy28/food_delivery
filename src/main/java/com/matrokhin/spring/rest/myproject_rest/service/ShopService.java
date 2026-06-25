package com.matrokhin.spring.rest.myproject_rest.service;

import com.matrokhin.spring.rest.myproject_rest.entity.Shop;
import com.matrokhin.spring.rest.myproject_rest.json.request.ShopRequest;
import com.matrokhin.spring.rest.myproject_rest.json.response.ShopResponse;

import java.util.List;

public interface ShopService {

    public List<Shop> getAllShops();

    public Shop saveShop(ShopRequest shop);

    public Shop getById(int id);

//    public Shop update(ShopRequest shop, int id);
    public Shop update(ShopRequest shopRequest, int id);

    public void delete(int id);
}
