package com.matrokhin.spring.rest.myproject_rest.json.response;

import com.matrokhin.spring.rest.myproject_rest.entity.Category;

public class CategoryResponse {

    private int id;
    private String name;

    public CategoryResponse(Category category) {
        this.id = category.getId();
        this.name = category.getName();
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
}
