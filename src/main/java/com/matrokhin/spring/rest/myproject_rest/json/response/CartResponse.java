package com.matrokhin.spring.rest.myproject_rest.json.response;

import com.matrokhin.spring.rest.myproject_rest.entity.Cart;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class CartResponse {

    private  double sum = 0;

    private List<ItemCountResponse> items = new ArrayList<>();

    public CartResponse(Cart cart) {
        items = cart.getItemsCountMap()
                .entrySet()
                .stream()
                .peek(e -> sum += e.getKey().getPrice() * e.getValue())
                .map(e -> new ItemCountResponse(e.getKey(), e.getValue()))
                .collect(Collectors.toList());
    }

    public double getSum() {
        return sum;
    }

    public List<ItemCountResponse> getItems() {
        return items;
    }
}
