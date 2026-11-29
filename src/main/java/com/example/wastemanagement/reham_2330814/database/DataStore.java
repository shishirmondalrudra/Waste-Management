package com.example.wastemanagement.reham_2330814.database;

import com.example.wastemanagement.reham_2330814.model.RecyclingCenterManager;
import com.example.wastemanagement.reham_2330814.model.User;
import com.example.wastemanagement.reham_2330814.model.WasteCollectionSupervisor;


import java.util.ArrayList;
import java.util.List;

public class DataStore {

    private static final List<User> users = new ArrayList<>();

    static {

        users.add(new WasteCollectionSupervisor(
                101,
                "Rahim Ahmed",
                "supervisor@gmail.com",
                "12345",
                1001,
                "Waste Collection",
                "Dhaka North"
        ));

        users.add(new RecyclingCenterManager(
                102,
                "Karim Hasan",
                "manager@gmail.com",
                "12345",
                1002,
                "Recycling",
                "Dhaka Recycling Center"
        ));
    }

    public static List<User> getUsers() {
        return users;
    }

    public static void addUser(User user) {
        users.add(user);
    }
}