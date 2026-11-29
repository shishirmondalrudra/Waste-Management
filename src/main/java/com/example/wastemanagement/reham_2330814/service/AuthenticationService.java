package com.example.wastemanagement.reham_2330814.service;

import com.example.wastemanagement.reham_2330814.database.DataStore;
import com.example.wastemanagement.reham_2330814.model.User;

public class AuthenticationService {

    public User login(String email, String password) {

        for (User user : DataStore.getUsers()) {

            if (user.getEmail().equalsIgnoreCase(email)
                    && user.checkPassword(password)) {

                return user;
            }
        }

        return null;
    }
}