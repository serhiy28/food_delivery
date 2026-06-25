package com.matrokhin.spring.rest.myproject_rest.service;

import com.matrokhin.spring.rest.myproject_rest.dao.CategoryDAO;
import com.matrokhin.spring.rest.myproject_rest.dao.ShopDAO;
import com.matrokhin.spring.rest.myproject_rest.entity.Category;
import com.matrokhin.spring.rest.myproject_rest.entity.Shop;
import com.matrokhin.spring.rest.myproject_rest.json.request.ShopRequest;
import com.matrokhin.spring.rest.myproject_rest.json.response.ShopResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;

@Service
public class ShopServiceImpl implements ShopService{

    @Autowired
    private ShopDAO shopDAO;

    @Autowired
    private CategoryDAO categoryDAO;

    @Autowired CategoryService categoryService;

    @Override
    @Transactional
    public List<Shop> getAllShops() {
        return shopDAO.getAllShops();
    }

    @Override
    @Transactional
    public Shop saveShop(ShopRequest shopRequest) {
        Shop savedShop = shopDAO.saveShop(mapShopRequestDTOToShop(shopRequest, null));
        return shopDAO.saveShop(addCategoriesToShop(savedShop, shopRequest));

    }

    @Override
    @Transactional
    public Shop getById(int id) {
          return shopDAO.getById(id);
    }

    @Override
    @Transactional
    public Shop update(ShopRequest shopRequest, int id) {
//        Shop shop1 = shopDAO.getById(id);
//        return shopDAO.saveShop(mapShopRequestDTOToShop(shop, shop1));
   Shop shop = mapShopRequestDTOToShop(shopRequest, getById(id));
   return shopDAO.saveShop(addCategoriesToShop(shop, shopRequest));
    }

    @Override
    @Transactional
    public void delete(int id) {
        shopDAO.delete(id);
    }

    private Shop addCategoriesToShop(Shop shop, ShopRequest requestDTO) {
        if (requestDTO.getCategoryIds() != null) {
            if (shop.getCategories() != null) {
                for (Category category : shop.getCategories()) {
                    category.getShops().remove(shop);
                }
            }
            requestDTO.getCategoryIds().forEach((id) -> {
                        Category category = categoryService.getById(id);
                        shop.getCategories().add(category);
                        category.getShops().add(shop);
                    }
            );
        }
        return shop;
    }



    private Shop mapShopRequestDTOToShop(ShopRequest shopRequestDTO, Shop shop) {
        if (shop == null) {
            shop = new Shop();
        }
        shop.setName(shopRequestDTO.getName());
        return shop;
    }

}
