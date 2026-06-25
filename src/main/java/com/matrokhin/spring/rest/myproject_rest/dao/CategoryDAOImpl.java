package com.matrokhin.spring.rest.myproject_rest.dao;

import com.matrokhin.spring.rest.myproject_rest.entity.Category;
import com.matrokhin.spring.rest.myproject_rest.entity.Shop;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CategoryDAOImpl implements CategoryDAO{

    @Autowired
    private EntityManager entityManager;
    @Override
    public List<Category> getAllCategories() {
        Query query = entityManager.createQuery("from Category ");
        List<Category> categories = query.getResultList();

        return categories;
    }

    @Override
    public Category saveCategory(Category category) {
      Category newCategory = entityManager.merge(category);
      category.setId(newCategory.getId());
      return category;

    }

    @Override
    public Category getById(int id) {
       Category category = entityManager.find(Category.class, id);
       return category;
    }

    @Override
    public void delete(int id) {
        Query query = entityManager.createQuery("delete from Category where id =: id");
        query.setParameter("id", id);
        query.executeUpdate();
    }


}
