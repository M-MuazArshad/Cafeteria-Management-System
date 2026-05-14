package com.cafeteria.cafeteriamanagementsystem.gui;

import com.cafeteria.cafeteriamanagementsystem.backend.Menu;
import com.cafeteria.cafeteriamanagementsystem.backend.UserManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class CreateAccPage  {

    private UserManager userManager;
    private Menu menu;
    public CreateAccPage(UserManager userManager,  Menu menu) {
        this.menu = menu;
        this.userManager = userManager;
    }


    public void start(Stage primaryStage) {

        GridPane layout = new GridPane();

        Scene createAccScene = new Scene(layout,600,400);
        primaryStage.setResizable(false);

        primaryStage.setTitle("Create Account Page");

        Label title = new Label("Create a Customer Account");
        title.setFont(new Font("Arial", 26));
        layout.setPadding(new Insets(30));
        layout.setHgap(10);
        layout.setVgap(10);
        layout.add(title,0,0,3,1);

        Label newUserName = new Label("Enter New UserName");
        Label newPassword = new Label("Enter New Password");

        TextField newUserNameField = new TextField();
        PasswordField newPasswordField = new PasswordField();

        layout.add(newUserName,0,1);
        layout.add(newPassword,0,2);

        layout.add(newUserNameField,1,1);
        layout.add(newPasswordField,1,2);

        Button createAccountButton = new Button("Create Account");
        Button backButton = new Button("Back");

        Label statusLabel = new Label();
        layout.add(statusLabel,1,5);

        createAccountButton.setOnAction(e -> {
            String userName = newUserNameField.getText();
            String password = newPasswordField.getText();

            if(userName.isEmpty() || password.isEmpty()) {
                statusLabel.setText("Please fill all the fields");
            }

            boolean created = userManager.createAccount(userName,password);
            if (created) {
                statusLabel.setText("Account Created Successfully");
            }
            else {
                statusLabel.setText("Username already exists");
            }
        });

        HBox buttonBox = new HBox();
        buttonBox.getChildren().addAll(createAccountButton,backButton);
        buttonBox.setAlignment(Pos.BASELINE_RIGHT);
        buttonBox.setSpacing(10);
        layout.add(buttonBox,1,3);

        Hyperlink returnToLogin = new Hyperlink("Already have an account?");
        layout.add(returnToLogin,0,4);

        backButton.setOnAction(e -> {
            LoginPage loginPage = new LoginPage(userManager,menu);
            loginPage.start(primaryStage);
        });

        returnToLogin.setOnAction(e -> {
            LoginPage loginPage = new LoginPage(userManager,menu);
            loginPage.start(primaryStage);
        });


        primaryStage.setScene(createAccScene);
        primaryStage.show();

    }
}
