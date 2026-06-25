package com.matrokhin.spring.rest.myproject_rest.service;

import com.matrokhin.spring.rest.myproject_rest.dao.CartDAO;
import com.matrokhin.spring.rest.myproject_rest.dao.CartDAOImpl;
import com.matrokhin.spring.rest.myproject_rest.dao.ItemDAO;
import com.matrokhin.spring.rest.myproject_rest.entity.Cart;
import com.matrokhin.spring.rest.myproject_rest.entity.Item;
import com.matrokhin.spring.rest.myproject_rest.json.request.CartRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CartServiceImpl implements CartService{
    @Autowired
    private CartDAO cartDAO;

    @Autowired
    private ItemDAO itemDAO;

    @Override
    @Transactional
    public void addItem(int cartId, int itemId) {
        Item item = itemDAO.getById(itemId);
        Cart cart = getById(cartId);

        cart.getItemsCountMap().putIfAbsent(item, 1);
        cartDAO.save(cart);
    }

    @Override
    @Transactional
    public Cart getById(int id) {
      return cartDAO.getById(id);
    }

    @Override
    @Transactional
    public Cart save(CartRequest cartRequest) {
        return cartDAO.save(mapCartRequestToCart(cartRequest, null));
    }




    private Cart mapCartRequestToCart(CartRequest cartRequest ,Cart cart) {
        if (cart == null) {
            cart = new Cart();
        }
        cart.setId(cartRequest.getUserId());
        return cart;
    }
}
