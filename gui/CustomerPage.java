package com.cafeteria.cafeteriamanagementsystem.gui;

import com.cafeteria.cafeteriamanagementsystem.backend.Menu;
import com.cafeteria.cafeteriamanagementsystem.backend.UserManager;
import com.cafeteria.cafeteriamanagementsystem.model.FoodItem;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.ArrayList;

public class CustomerPage {

    private UserManager userManager;
    private Menu menu;

    private ArrayList<FoodItem> cart = new ArrayList<>();

    public CustomerPage(Menu menu, UserManager userManager) {
        this.menu = menu;
        this.userManager = userManager;
    }

    public void start(Stage primaryStage) {

        primaryStage.setTitle("Customer Page");
        primaryStage.setResizable(false);

        GridPane layout = new GridPane();
        layout.setHgap(10);
        layout.setVgap(30);
        layout.setAlignment(Pos.CENTER);

        Label customerMenu = new Label("Customer Menu");
        customerMenu.setFont(new Font("Arial", 26));
        layout.add(customerMenu, 0, 0);

        Button viewMenu = new Button("View Menu");
        Button placeOrders = new Button("Place Orders");
        Button confirmOrder = new Button("Confirm Order");
        Button viewBill = new Button("View Bill");
        Button logout = new Button("Logout");

        VBox buttonBox = new VBox(10);
        buttonBox.getChildren().addAll(viewMenu, placeOrders, confirmOrder, viewBill, logout);
        buttonBox.setAlignment(Pos.CENTER);
        layout.add(buttonBox, 0, 1);


        viewMenu.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Food Menu");
            alert.setHeaderText("Available Food Items");
            alert.setContentText(menu.getMenuString());
            alert.show();
        });



        placeOrders.setOnAction(e -> {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setHeaderText("Enter Item Number");
            String result = dialog.showAndWait().get();

            int number = Integer.parseInt(result);
            FoodItem item = menu.getFoodItemByNumber(number);

            if(item != null) {
                cart.add(item);
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setContentText("Item Added to Cart!");
                alert.show();
            }
            else {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Item Not Found!");
                alert.show();
            }
        });


        confirmOrder.setOnAction(e -> {
            menu.orderConfirm(cart);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Order Confirmed!");
            alert.show();
        });



        viewBill.setOnAction(e -> {
            if(cart.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setContentText("No items in cart!");
                alert.show();
                return;
            }

            double total = 0;
            StringBuilder bill = new StringBuilder();

            for(FoodItem item : cart) {
                bill.append(item).append("\n");
                total += item.getPrice();
            }

            bill.append("\nTotal: ").append(total);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setHeaderText("Customer Bill");
            alert.setContentText(bill.toString());
            alert.show();
        });



        logout.setOnAction(event -> {
            LoginPage loginPage = new LoginPage(userManager, menu);
            loginPage.start(primaryStage);
        });

        Scene scene = new Scene(layout, 600, 400);
        layout.setPadding(new Insets(30));
        buttonBox.setSpacing(20);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}