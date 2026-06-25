package com.matrokhin.spring.rest.myproject_rest.controller;

import com.matrokhin.spring.rest.myproject_rest.entity.Cart;
import com.matrokhin.spring.rest.myproject_rest.json.response.CartResponse;
import com.matrokhin.spring.rest.myproject_rest.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CartController {

    @Autowired
    private CartService cartService;

    @PutMapping("/carts/add-item/{cartId}/{itemId}")
    public void addItemToCart(@PathVariable int cartId, @PathVariable int itemId) {
        cartService.addItem(cartId, itemId);
    }

    @GetMapping("/carts/{id}")
    public CartResponse getById(@PathVariable("id") int id) {
        return new CartResponse(cartService.getById(id));
    }
}
