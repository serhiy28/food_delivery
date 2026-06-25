package com.matrokhin.spring.rest.myproject_rest.json.response;

import com.matrokhin.spring.rest.myproject_rest.entity.Shop;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ShopResponse {

    private int id;

    private String name;

    private List<CategoryResponse> categories = new ArrayList<>();

    public ShopResponse(Shop shop) {
        this.id = shop.getId();
        this.name = shop.getName();
        if (shop.getCategories() != null) {
            this.categories = shop.getCategories()
                    .stream()
                    .map(CategoryResponse::new)
                    .collect(Collectors.toList());
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<CategoryResponse> getCategories() {
        return categories;
    }

    public void setCategories(List<CategoryResponse> categories) {
        this.categories = categories;
    }
}
