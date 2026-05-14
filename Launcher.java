package com.cafeteria.cafeteriamanagementsystem;

import com.cafeteria.cafeteriamanagementsystem.backend.Menu;
import com.cafeteria.cafeteriamanagementsystem.backend.UserManager;
import com.cafeteria.cafeteriamanagementsystem.gui.LoginPage;
import com.cafeteria.cafeteriamanagementsystem.model.FoodItem;
import javafx.application.Application;
import javafx.stage.Stage;

public class Launcher extends Application {

    @Override
    public void start(Stage primaryStage) {

        UserManager userManager = new UserManager();
        Menu menu = new Menu();

        menu.addItem(new FoodItem("F1", "Burger", 250));
        menu.addItem(new FoodItem("F2", "Pizza", 500));
        menu.addItem(new FoodItem("F3", "Fries", 150));
        menu.addItem(new FoodItem("F4", "Coke", 100));
        menu.addItem(new FoodItem("F5", "Sauce", 50));

        LoginPage loginPage = new LoginPage(userManager, menu);
        loginPage.start(primaryStage);
    }

    public static void main(String[] args) {
        launch(args);
    }
}