package com.cafeteria.cafeteriamanagementsystem.backend;

import com.cafeteria.cafeteriamanagementsystem.model.FoodItem;
import java.util.ArrayList;

public class Menu implements MenuInterface {
    private final ArrayList<FoodItem> menu = new ArrayList<>();
    private final ArrayList<FoodItem> orders = new ArrayList<>();

    public void addItem(FoodItem item){
        menu.add(item);
    }

    public boolean updateItem(String input, String newName, double newPrice){
        input = input.trim();
        for(FoodItem item : menu){
            if(item.getId().equals(input) || item.getName().equalsIgnoreCase(input)){
                item.setName(newName);
                item.setPrice(newPrice);
                return true;
            }
        }
        return false;
    }

    public boolean deleteItem(String input){
        input = input.trim();
        for(int i = 0; i < menu.size(); i++) {
            FoodItem item = menu.get(i);
            if(item.getId().equals(input) || item.getName().equalsIgnoreCase(input)) {
                menu.remove(i);
                return true;
            }
        }
        return false;
    }

    public FoodItem getFoodItemByNumber(int input){
        for(int i =0; i<menu.size();i++) {
            if (input >= 1 && input <= menu.size()) {
                return menu.get(input-1);
            }
        }
        return null;
    }

    public String getMenuString() {
        if(menu.isEmpty()) {
            return "Food Menu is Empty!";
        }

        StringBuilder items = new StringBuilder();

        for(int i = 0; i < menu.size(); i++) {
            items.append((i + 1)).append(". ").append(menu.get(i)).append("\n");
        }
        return items.toString();
    }

    public void orderConfirm(ArrayList<FoodItem> cart) {
        if(cart.isEmpty()) {
            return;
        }
        for(FoodItem item : cart) {
            addOrder(item);
        }
        cart.clear();
    }

    public String getOrdersString() {
        if(orders.isEmpty()) {
            return "No Orders Yet!";
        }

        StringBuilder items = new StringBuilder();

        for(FoodItem item : orders) {
            items.append(item).append("\n");
        }
        return items.toString();
    }

    public void addOrder(FoodItem item){
        orders.add(item);
    }

}
