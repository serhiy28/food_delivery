package com.matrokhin.spring.rest.myproject_rest.controller;

import com.matrokhin.spring.rest.myproject_rest.entity.User;
import com.matrokhin.spring.rest.myproject_rest.json.request.UserRequest;
import com.matrokhin.spring.rest.myproject_rest.json.response.UserResponse;
import com.matrokhin.spring.rest.myproject_rest.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/users")
    public List<User> getAllUsers() {
//        List<User> users = userService.getAllUsers();

        return userService.getAllUsers();
    }

    @PostMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public UserResponse saveUser(@RequestBody UserRequest userRequest) {
       return new UserResponse(userService.saveUser(userRequest));
    }

    @GetMapping("/users/{id}")
    public UserResponse getUserById(@PathVariable int id) {
        return new UserResponse(userService.getUserById(id));
    }

    @GetMapping("/users/name/{name}")
    public List<User> getUserByName(@PathVariable String name) {
        List<User> users = userService.getUserByName(name);
        return users;
    }
    @PutMapping("/users/{id}")
    public UserResponse updateUser(@RequestBody UserRequest userRequest, @PathVariable("id") int id) {
       return new UserResponse(userService.updateUser(userRequest, id));
    }

    @DeleteMapping("/users/{id}")
    public void deleteUser(@PathVariable int id) {
        userService.deleteUser(id);
    }

}
