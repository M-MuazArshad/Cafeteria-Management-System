package com.cafeteria.cafeteriamanagementsystem.gui;

import com.cafeteria.cafeteriamanagementsystem.backend.Menu;
import com.cafeteria.cafeteriamanagementsystem.backend.UserManager;
import com.cafeteria.cafeteriamanagementsystem.model.Admin;
import com.cafeteria.cafeteriamanagementsystem.model.Customer;
import com.cafeteria.cafeteriamanagementsystem.model.User;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class LoginPage  {

    private UserManager userManager;
    private Menu menu;

    public LoginPage(UserManager userManager, Menu menu) {
        this.userManager = userManager;
        this.menu = menu;
    }

    public void start(Stage stage){
        GridPane layout = new GridPane();
        Scene loginScene = new Scene(layout,600,400);
        stage.setResizable(false);
        stage.setTitle("Login Page");
        Label welcome = new Label("Cafeteria Management System");

        layout.setPadding(new Insets(30));
        layout.setHgap(10);
        layout.setVgap(10);
        layout.add(welcome,0,0,3,1);
        welcome.setFont(new Font("Ariel",26));
        welcome.setAlignment(Pos.CENTER);

        Label usernameLabel = new Label("Username");
        Label passwordLabel = new Label("Password");

        TextField usernameField = new TextField();
        PasswordField passwordField = new PasswordField();

        Button loginButton = new Button("Login");
        Button exitButton = new Button("Exit");

        layout.add(usernameLabel,0,1);
        layout.add(passwordLabel,0,2);

        layout.add(usernameField,1,1);
        layout.add(passwordField,1,2);

        VBox links = new VBox();

        Hyperlink createAccountLink = new Hyperlink("Create Account");
        Hyperlink forgotLink = new Hyperlink("Forgot Password?");

        links.getChildren().addAll(forgotLink,createAccountLink);
        layout.add(links,0,5);

        createAccountLink.setOnAction(e -> {
            CreateAccPage createAccPage = new CreateAccPage(userManager,menu);
            createAccPage.start(stage);
        });

        forgotLink.setOnAction(e -> {
            ForgetPassPage forgetPassPage = new ForgetPassPage(userManager,menu);
            forgetPassPage.start(stage);

        });

        HBox buttonBox = new HBox();
        buttonBox.getChildren().addAll(loginButton,exitButton);
        buttonBox.setAlignment(Pos.BASELINE_RIGHT);
        buttonBox.setSpacing(10);
        layout.add(buttonBox,1,4);

        Label statusLabel  = new Label();

        exitButton.setOnAction(e -> {System.exit(0);});

        loginButton.setOnAction(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();

            User user = userManager.login(username,password);

            if(user!=null){
                statusLabel.setText("Login Successful");
            }
            else{
                statusLabel.setText("Invalid Username or Password");
            }

            if(user instanceof Admin){
                AdminPage adminPage = new AdminPage(menu,userManager);
                adminPage.start(stage);
            }

            if(user instanceof Customer){
                CustomerPage customerPage = new CustomerPage(menu,userManager);
                customerPage.start(stage);
            }
        });

        layout.add(statusLabel,0,6,3,1);

        stage.setScene(loginScene);
        stage.show();
    }
}
