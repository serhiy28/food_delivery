package com.matrokhin.spring.rest.myproject_rest.service;

import com.matrokhin.spring.rest.myproject_rest.entity.Category;
import com.matrokhin.spring.rest.myproject_rest.entity.Shop;
import com.matrokhin.spring.rest.myproject_rest.json.request.CategoryRequest;

import java.util.List;

public interface CategoryService {

    public List<Category> getAllCategories();

    public Category saveCategory(CategoryRequest categoryRequest);

    public Category update(CategoryRequest categoryRequest, int id);

    public Category getById(int id);

    public void delete(int id);
}
