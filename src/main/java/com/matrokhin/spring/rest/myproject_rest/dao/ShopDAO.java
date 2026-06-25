package com.matrokhin.spring.rest.myproject_rest.dao;

import com.matrokhin.spring.rest.myproject_rest.entity.Category;
import com.matrokhin.spring.rest.myproject_rest.entity.Item;
import com.matrokhin.spring.rest.myproject_rest.entity.Shop;

import java.util.List;

public interface ShopDAO {

    public List<Shop> getAllShops();

    public Shop saveShop(Shop shop);


    public Shop getById(int id);

    public void delete(int id);




}
