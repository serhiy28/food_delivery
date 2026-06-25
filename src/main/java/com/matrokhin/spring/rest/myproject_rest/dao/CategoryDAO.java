package com.matrokhin.spring.rest.myproject_rest.dao;

import com.matrokhin.spring.rest.myproject_rest.entity.Category;
import com.matrokhin.spring.rest.myproject_rest.entity.Shop;

import java.util.List;

public interface CategoryDAO {

    public List<Category> getAllCategories();

    public Category saveCategory(Category category);

    public Category getById(int id);

    public void delete(int id);
}
