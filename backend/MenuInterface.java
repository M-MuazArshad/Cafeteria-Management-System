package com.cafeteria.cafeteriamanagementsystem.backend;

import com.cafeteria.cafeteriamanagementsystem.model.FoodItem;

public interface MenuInterface {
    void addItem(FoodItem item);
    boolean updateItem(String input, String newName, double newPrice);
    boolean deleteItem(String input);
    void addOrder(FoodItem item);
    String getMenuString();
    String getOrdersString();
}