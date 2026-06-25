package com.matrokhin.spring.rest.myproject_rest.json.response;

import com.matrokhin.spring.rest.myproject_rest.entity.Item;

public class ItemCountResponse {

    private ItemResponse itemResponse;

    private Integer count;

    public ItemCountResponse(Item item, Integer count) {
        this.itemResponse = new ItemResponse(item);
        this.count = count;
    }

    public ItemResponse getItemResponse() {
        return itemResponse;
    }

    public void setItemResponse(ItemResponse itemResponse) {
        this.itemResponse = itemResponse;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }
}
