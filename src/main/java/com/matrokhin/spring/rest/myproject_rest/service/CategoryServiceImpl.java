package com.matrokhin.spring.rest.myproject_rest.service;

import com.matrokhin.spring.rest.myproject_rest.dao.CategoryDAO;
import com.matrokhin.spring.rest.myproject_rest.entity.Category;
import com.matrokhin.spring.rest.myproject_rest.entity.Shop;
import com.matrokhin.spring.rest.myproject_rest.json.request.CategoryRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService{
    @Autowired
    private CategoryDAO categoryDAO;
    @Override
    @Transactional
    public List<Category> getAllCategories() {
        return categoryDAO.getAllCategories();
    }

    @Override
    @Transactional
    public Category saveCategory(CategoryRequest categoryRequest) {
        Category category = categoryDAO.saveCategory(mapCategoryRequestDTOToCategory(categoryRequest, null));
        return category;
    }

    @Override
    @Transactional
    public Category update(CategoryRequest categoryRequest, int id) {
        Category category = categoryDAO.saveCategory(mapCategoryRequestDTOToCategory(categoryRequest, getById(id)));
        return category;
    }

    @Override
    @Transactional
    public Category getById(int id) {
        return categoryDAO.getById(id);
    }

    @Override
    @Transactional
    public void delete(int id) {
        categoryDAO.delete(id);
    }


    private Category mapCategoryRequestDTOToCategory(CategoryRequest categoryRequest, Category category) {
       if(category == null) {
           category = new Category();
       }
       category.setName(categoryRequest.getName());
       return category;
    }
}
