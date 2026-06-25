package com.matrokhin.spring.rest.myproject_rest.dao;

import com.matrokhin.spring.rest.myproject_rest.entity.Cart;
import com.matrokhin.spring.rest.myproject_rest.entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.Collections;
import java.util.List;

@Repository
public class UserDAOImpl implements UserDAO{

    @Autowired
    private EntityManager entityManager;
    @Override
    public List<User> getAllUsers() {
        Query query = entityManager.createQuery("from User");
        List<User> users = query.getResultList();

        return users;
    }


    @Override
    public User saveUser(User user) {
//        if (user.getId() == 0) {
//            entityManager.persist(user);
//        } else {
//            user = entityManager.merge(user);
//        }
        User newUser = entityManager.merge(user);
        user.setId(newUser.getId());
        return user;
    }

    @Override
    public User getUserById(int id) {
       User user = entityManager.find(User.class, id);

       return user;
    }

    @Override
    public List<User> getUserByName(String name) {
        Query query = entityManager.createQuery("from User where name = :name", User.class);
        query.setParameter("name", name);
        List<User> users = query.getResultList();
        if (users != null) {
            return users;
        }
        return Collections.emptyList();

    }

    @Override
    public void deleteUser(int id) {
        Query query = entityManager.createQuery("delete from User where id = :id");
        query.setParameter("id", id);
        query.executeUpdate();
    }


}
