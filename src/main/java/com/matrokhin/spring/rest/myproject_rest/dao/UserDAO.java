package com.matrokhin.spring.rest.myproject_rest.dao;

import com.matrokhin.spring.rest.myproject_rest.entity.User;

import java.util.List;

public interface UserDAO {

    public List<User> getAllUsers();

    public User saveUser(User user);

    public User getUserById(int id);

    public List<User> getUserByName(String name);

    public void deleteUser(int id);


}
