package com.matrokhin.spring.rest.myproject_rest.dao;

import com.matrokhin.spring.rest.myproject_rest.entity.Cart;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public class CartDAOImpl implements CartDAO{

    @Autowired
    private EntityManager entityManager;
    @Override

    public Cart save(Cart cart) {
        Cart newCart = entityManager.merge(cart);
        cart.setId(newCart.getId());
        return cart;
    }

    @Override
    public Cart getById(int id) {
        Cart cart = entityManager.find(Cart.class, id);
        return cart;
    }



}
