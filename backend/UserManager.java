package com.cafeteria.cafeteriamanagementsystem.backend;

import com.cafeteria.cafeteriamanagementsystem.model.Admin;
import com.cafeteria.cafeteriamanagementsystem.model.Customer;
import com.cafeteria.cafeteriamanagementsystem.model.User;

import java.util.ArrayList;

public class UserManager {

    ArrayList<User> users = new ArrayList<>();

    public UserManager() {
        users.add(new Admin("admin", "123"));
    }

    public boolean createAccount(String username, String password) {
        for (User user : users) {
            if(user.getUsername().equals(username)) {
                return false;
            }
        }
        users.add(new Customer(username, password));
        return true;
    }

    public User login(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    public String forgetPassword(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)){
                return user.getPassword();
            }
        }
        return null;
    }
}