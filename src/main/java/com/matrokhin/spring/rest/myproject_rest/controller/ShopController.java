package com.matrokhin.spring.rest.myproject_rest.controller;

import com.matrokhin.spring.rest.myproject_rest.entity.Shop;
import com.matrokhin.spring.rest.myproject_rest.json.request.ShopRequest;
import com.matrokhin.spring.rest.myproject_rest.json.response.ShopResponse;
import com.matrokhin.spring.rest.myproject_rest.service.ShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ShopController {

    @Autowired
    private ShopService shopService;

    @GetMapping("/shops")
    public List<Shop> getAllShops() {
        return shopService.getAllShops();
    }

    @PostMapping("/shops")
    public ShopResponse saveShop(@RequestBody ShopRequest shop) {
        return new ShopResponse(shopService.saveShop(shop));
    }

    @GetMapping("/shops/{id}")
    public ShopResponse get(@PathVariable("id") int id) {
        return new ShopResponse(shopService.getById(id));
    }

    @PutMapping("/shops/{id}")
    public ShopResponse update(@RequestBody ShopRequest shopRequest, @PathVariable("id") int id) {
        return new ShopResponse(shopService.update(shopRequest, id));
    }

    @DeleteMapping("/shops/{id}")
    public void delete(@PathVariable("id") int id) {
        shopService.delete(id);
    }
}
