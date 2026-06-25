package com.matrokhin.spring.rest.myproject_rest.json.request;


import java.util.HashSet;
import java.util.Set;


public class ShopRequest {
    private String name;
    private Set<Integer> categoryIds = new HashSet<>();

    public String getName() {
        return name;
    }

    public Set<Integer> getCategoryIds() {
        return categoryIds;
    }
}
