package com.matrokhin.spring.rest.myproject_rest.service;

import com.matrokhin.spring.rest.myproject_rest.dao.CartDAO;
import com.matrokhin.spring.rest.myproject_rest.dao.UserDAO;
import com.matrokhin.spring.rest.myproject_rest.entity.Cart;
import com.matrokhin.spring.rest.myproject_rest.entity.User;
import com.matrokhin.spring.rest.myproject_rest.json.request.CartRequest;
import com.matrokhin.spring.rest.myproject_rest.json.request.UserRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{

    @Autowired
    private UserDAO userDAO;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private CartDAO cartDAO;
    @Override
    @Transactional
    public List<User> getAllUsers() {
        return userDAO.getAllUsers();
    }

    @Override
    @Transactional
    public User saveUser(UserRequest userRequest) {
        User user = userDAO.saveUser(mapUserRequestToUser(userRequest, null));
        return user;
    }

    @Override
    @Transactional
    public User updateUser(UserRequest userRequest, int id) {
        User user = userDAO.saveUser(mapUserRequestToUser(userRequest, getUserById(id)));
        return user;

    }

    @Override
    @Transactional
    public User getUserById(int id) {
        return userDAO.getUserById(id);
    }

    @Override
    @Transactional
    public List<User> getUserByName(String name) {
        return userDAO.getUserByName(name);
    }

    @Override
    @Transactional
    public void deleteUser(int id) {

        userDAO.deleteUser(id);
    }

    private User mapUserRequestToUser(UserRequest userRequest, User user) {
        if (user == null) {
            user = new User();
        }

        user.setName(userRequest.getName());
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        user.setAge(userRequest.getAge());

    if (user.getCart() == null) {
        Cart cart = new Cart();
        cart.setUser(user);
        user.setCart(cart);

    }


        return user;
    }


}
