package com.matrokhin.spring.rest.myproject_rest.json.request;

public class CartRequest {

    private int userId;

    public CartRequest() {
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }
}
