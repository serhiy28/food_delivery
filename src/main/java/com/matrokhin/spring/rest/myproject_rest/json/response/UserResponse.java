package com.matrokhin.spring.rest.myproject_rest.json.response;

import com.matrokhin.spring.rest.myproject_rest.entity.User;

public class UserResponse {

    private String name;
    private int age;

    public UserResponse(User user) {
        this.name = user.getName();
        this.age = user.getAge();
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
