package com.matrokhin.spring.rest.myproject_rest.dao;

import com.matrokhin.spring.rest.myproject_rest.entity.Cart;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CartDAO {

    public Cart save(Cart cart);

    public Cart getById(int id);


}
