package com.matrokhin.spring.rest.myproject_rest.entity;


import jakarta.persistence.*;

import java.util.HashMap;
import java.util.Map;

@Entity
@Table(name = "carts")
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

//    @OneToOne(mappedBy = "cart", fetch = FetchType.LAZY)
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    private User user;

    @ElementCollection(fetch = FetchType.EAGER)
    @JoinTable(name = "item_count_cart_mapping",
            joinColumns = {@JoinColumn(name = "cart_id", referencedColumnName = "id")})
    @MapKeyJoinColumn(name = "item_id")
    @Column(name = "mapped_value")
    private Map<Item, Integer> itemsCountMap = new HashMap<>();

    public Cart() {
    }

    public Cart(User user, Map<Item, Integer> itemsCountMap) {
        this.user = user;
        this.itemsCountMap = itemsCountMap;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Map<Item, Integer> getItemsCountMap() {
        return itemsCountMap;
    }

    public void setItemsCountMap(Map<Item, Integer> itemsCountMap) {
        this.itemsCountMap = itemsCountMap;
    }
}
