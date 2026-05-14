package com.cafeteria.cafeteriamanagementsystem.gui;

import com.cafeteria.cafeteriamanagementsystem.backend.Menu;
import com.cafeteria.cafeteriamanagementsystem.backend.UserManager;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class ForgetPassPage  {

    private UserManager userManager;
    private Menu menu;

    public ForgetPassPage(UserManager userManager, Menu menu) {
        this.userManager = userManager;
        this.menu = menu;
    }

    public void start(Stage primaryStage) {

        GridPane layout = new GridPane();

        Scene forgotPassScene = new Scene(layout,600,400);
        primaryStage.setResizable(false);
        primaryStage.setTitle("Forgot Password Page");
        layout.setPadding(new Insets(30));
        layout.setHgap(10);
        layout.setVgap(10);

        Label title = new Label("Forgot Password");
        title.setFont(new Font("Arial", 26));

        Label usernameLabel = new Label("Enter your Username");
        TextField usernameField = new TextField();

        Button forgotButton = new Button("Forgot Password");
        Button backButton = new Button("Back");

        HBox buttonBox = new HBox();
        buttonBox.getChildren().addAll(backButton,forgotButton);
        buttonBox.setAlignment(Pos.BASELINE_RIGHT);
        buttonBox.setSpacing(10);
        layout.add(buttonBox,1,3);

        layout.add(title,0,0,3,1);
        layout.add(usernameLabel,0,1);
        layout.add(usernameField,1,1);

        Label statusLabel = new Label();
        layout.add(statusLabel,0,5);

        forgotButton.setOnAction(e -> {
            String username = usernameField.getText();
            String recoverPassword = userManager.forgetPassword(username);

            if(recoverPassword!=null){
                statusLabel.setText("Your Password is: "+recoverPassword);
            }
            else{
                statusLabel.setText("Username not found");
            }
        });

        backButton.setOnAction(e -> {
            LoginPage loginPage = new LoginPage(userManager,menu);
            loginPage.start(primaryStage);
        });

        primaryStage.setScene(forgotPassScene);
        primaryStage.show();

    }
}
