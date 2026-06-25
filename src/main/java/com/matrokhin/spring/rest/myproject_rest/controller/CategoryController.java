package com.matrokhin.spring.rest.myproject_rest.controller;

import com.matrokhin.spring.rest.myproject_rest.entity.Category;
import com.matrokhin.spring.rest.myproject_rest.json.request.CategoryRequest;
import com.matrokhin.spring.rest.myproject_rest.json.response.CategoryResponse;
import com.matrokhin.spring.rest.myproject_rest.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/categories")
    public List<Category> getAllCategories() {
        return categoryService.getAllCategories();
    }

    @PostMapping("/categories")
    public CategoryResponse saveCategory(@RequestBody CategoryRequest categoryRequest) {
        return new CategoryResponse(categoryService.saveCategory(categoryRequest));
    }

    @PutMapping("/categories/{id}")
    public CategoryResponse update(@RequestBody CategoryRequest categoryRequest, @PathVariable("id") int id) {
        return new CategoryResponse(categoryService.update(categoryRequest, id));
    }

    @DeleteMapping("/categories/{id}")
    public void delete(@PathVariable("id") int id) {
        categoryService.delete(id);
    }

}

