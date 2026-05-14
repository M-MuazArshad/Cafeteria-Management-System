package com.cafeteria.cafeteriamanagementsystem.model;

public class FoodItem {
    private String id;
    private String name;
    private double price;

    public FoodItem(String id,String name,double price){
        this.setId(id);
        this.setName(name);
        this.setPrice(price);
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
    @Override
    public String toString(){
        return String.format("ID: %s | Name: %s | Price: %.2f", id, name, price);
    }
}

