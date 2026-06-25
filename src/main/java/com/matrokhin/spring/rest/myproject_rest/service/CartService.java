package com.matrokhin.spring.rest.myproject_rest.service;

import com.matrokhin.spring.rest.myproject_rest.entity.Cart;
import com.matrokhin.spring.rest.myproject_rest.json.request.CartRequest;

public interface CartService {

    public void addItem(int cartId, int itemId);

    public Cart getById(int id);

    public Cart save(CartRequest cartRequest);
}
