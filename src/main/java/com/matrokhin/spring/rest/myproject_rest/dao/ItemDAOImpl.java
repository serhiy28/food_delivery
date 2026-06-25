package com.matrokhin.spring.rest.myproject_rest.dao;

import com.matrokhin.spring.rest.myproject_rest.entity.Item;
import com.matrokhin.spring.rest.myproject_rest.entity.Shop;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ItemDAOImpl implements ItemDAO{

    @Autowired
    private EntityManager entityManager;
    @Override
    public List<Item> getAllItems() {
        Query query = entityManager.createQuery("from Item");
        List<Item> items = query.getResultList();
        return items;
    }

    @Override
    public Item getById(int id) {
        Item item = entityManager.find(Item.class, id );
        return item;
    }

    @Override
    public Item save(Item item) {
        Item newItem = entityManager.merge(item);
        item.setId(newItem.getId());
        return item;
    }

    @Override
    public void delete(int id) {
        Query query = entityManager.createQuery("delete from Item where id =: id");
        query.setParameter("id", id);
        query.executeUpdate();
    }

    @Override
    public List<Item> getAllItemsWithShopId(int shopId) {

        Query query = entityManager.createQuery("from Item where shop.id =: shopId");
        query.setParameter("shopId", shopId);
        List<Item> items = query.getResultList();
        return items;

    }
}
