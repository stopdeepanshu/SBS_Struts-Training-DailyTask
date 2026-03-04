package com.training.dao;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;

import com.training.model.User;

@Repository
public class UserDAO {

    @PersistenceContext
    private EntityManager entityManager;

    public User getUser(String username, String password) {

        try {
            return entityManager.createQuery(
                    "SELECT u FROM User u WHERE u.username=:u AND u.password=:p",
                    User.class)
                    .setParameter("u", username)
                    .setParameter("p", password)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }
}