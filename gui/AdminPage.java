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

public class AdminPage {

    private UserManager userManager;
    private Menu menu;

    public AdminPage(Menu menu, UserManager userManager) {
        this.menu = menu;
        this.userManager = userManager;
    }

    public void start(Stage primaryStage) {

        primaryStage.setTitle("Admin Page");
        primaryStage.setResizable(false);

        GridPane layout = new GridPane();
        layout.setHgap(10);
        layout.setVgap(30);
        layout.setAlignment(Pos.CENTER);

        Label adminMenu = new Label("Admin Menu");
        adminMenu.setFont(new Font("Arial", 26));
        layout.add(adminMenu, 0, 0);

        Button addButton = new Button("Add Food Item");
        Button updateButton = new Button("Update Food Item");
        Button deleteButton = new Button("Delete Food Item");
        Button viewMenuButton = new Button("View Menu");
        Button viewOrdersButton = new Button("View Orders");
        Button logoutButton = new Button("Logout");

        VBox buttonBox = new VBox();
        buttonBox.getChildren().addAll(addButton, updateButton, deleteButton, viewMenuButton, viewOrdersButton, logoutButton);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setSpacing(15);
        layout.add(buttonBox, 0, 1);


        addButton.setOnAction(e -> {
            TextInputDialog idDialog = new TextInputDialog();
            idDialog.setHeaderText("Enter Food ID");
            String id = idDialog.showAndWait().get();
            TextInputDialog nameDialog = new TextInputDialog();
            nameDialog.setHeaderText("Enter Food Name");
            String name = nameDialog.showAndWait().get();
            TextInputDialog priceDialog = new TextInputDialog();
            priceDialog.setHeaderText("Enter Food Price");
            double price = Double.parseDouble(priceDialog.showAndWait().get());

            menu.addItem(new FoodItem(id, name, price));

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setContentText("Food Item Added Successfully!");
            alert.show();
        });



        updateButton.setOnAction(e -> {
            TextInputDialog idDialog = new TextInputDialog();
            idDialog.setHeaderText("Enter Item ID or Name to Update");
            String id = idDialog.showAndWait().orElse(null);
            if(id.isEmpty() || id.equals(null)) {
                return;
            }
            TextInputDialog nameDialog = new TextInputDialog();
            nameDialog.setHeaderText("Enter New Name");
            String name = nameDialog.showAndWait().get();
            TextInputDialog priceDialog = new TextInputDialog();
            priceDialog.setHeaderText("Enter New Price");
            double price = Double.parseDouble(priceDialog.showAndWait().get());

            boolean updated = menu.updateItem(id, name, price);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);

            if (updated) {
                alert.setContentText("Item Updated Successfully!");
            }
            else{
                alert.setAlertType(Alert.AlertType.ERROR);
                alert.setContentText("Item not found! Update failed.");
            }
            alert.show();
        });



        deleteButton.setOnAction(e -> {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setHeaderText("Enter Item ID or Name to Delete");
            String id = dialog.showAndWait().get();

            boolean deleted = menu.deleteItem(id);
            Alert alert = new Alert(Alert.AlertType.INFORMATION);

            if (deleted) {
                alert.setContentText("Item Deleted Successfully!");
            }
            else{
                alert.setAlertType(Alert.AlertType.ERROR);
                alert.setContentText("Item not found! Delete failed.");
            }
            alert.show();
        });



        viewMenuButton.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Food Menu");
            alert.setHeaderText("Available Items");
            alert.setContentText(menu.getMenuString());
            alert.show();
        });



        viewOrdersButton.setOnAction(e -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Orders");
            alert.setHeaderText("Customer Orders");
            alert.setContentText(menu.getOrdersString());
            alert.show();
        });



        logoutButton.setOnAction(e -> {
            LoginPage loginPage = new LoginPage(userManager, menu);
            loginPage.start(primaryStage);
        });

        Scene scene = new Scene(layout, 600, 400);
        layout.setPadding(new Insets(30));
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}