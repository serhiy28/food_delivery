package com.matrokhin.spring.rest.myproject_rest.service;

import com.matrokhin.spring.rest.myproject_rest.entity.User;
import com.matrokhin.spring.rest.myproject_rest.json.request.UserRequest;

import java.util.List;

public interface UserService {

    public List<User> getAllUsers();
    public User saveUser(UserRequest userRequest);

    public User updateUser(UserRequest userRequest, int id);

    public User getUserById(int id);

    public List<User> getUserByName(String name);

    public void deleteUser(int id);
}
