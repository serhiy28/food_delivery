package com.matrokhin.spring.rest.myproject_rest.dao;

import com.matrokhin.spring.rest.myproject_rest.entity.Category;
import com.matrokhin.spring.rest.myproject_rest.entity.Item;
import com.matrokhin.spring.rest.myproject_rest.entity.Shop;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ShopDAOImpl implements ShopDAO{
    @Autowired
    private EntityManager entityManager;
    @Override
    public List<Shop> getAllShops() {
        Query query = entityManager.createQuery("from Shop");
        List<Shop> shops = query.getResultList();
        return shops;
    }

    @Override
    public Shop saveShop(Shop shop) {
        Shop newShop = entityManager.merge(shop);
        shop.setId(newShop.getId());
        return shop;
    }

    @Override
    public Shop getById(int id) {
        Shop shop = entityManager.find(Shop.class, id);
        return shop;
    }

    @Override
    public void delete(int id) {
        Query query = entityManager.createQuery("delete from Shop where id =: id");
        query.setParameter("id", id);
        query.executeUpdate();
    }




}
