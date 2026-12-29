package com.group5.hostelmaintenance;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class LoginGUI extends Application {

    
    private final String GREEN = "#176B55";
    private final String LIGHT_GREEN = "#E8F3EF";

    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #F4F7F5;");

        
        VBox header = new VBox(5);
        header.setPadding(new Insets(20, 30, 20, 30));
        header.setStyle("-fx-background-color: " + GREEN + ";");
        header.setAlignment(Pos.CENTER);

        Label title = new Label("HOSTEL MAINTENANCE SYSTEM");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 22));
        title.setTextFill(Color.WHITE);

        Label subtitle = new Label("Mahallah Maintenance Login Portal");
        subtitle.setFont(Font.font("Arial", 13));
        subtitle.setTextFill(Color.WHITE);

        header.getChildren().addAll(title, subtitle);
        root.setTop(header);

        
        VBox formCard = new VBox(14);
        formCard.setPadding(new Insets(30));
        formCard.setMaxWidth(400);
        formCard.setStyle(
            "-fx-background-color: white; " +
            "-fx-background-radius: 12; " +
            "-fx-border-color: #E0E7E3; " +
            "-fx-border-radius: 12; " +
            "-fx-effect: dropshadow(three-pass-box, rgba(0,0,0,0.06), 10, 0, 0, 4);"
        );

        Label formTitle = new Label("Sign In");
        formTitle.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        formTitle.setTextFill(Color.web(GREEN));

        
        Label roleLabel = new Label("Select User Role");
        roleLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        
        ComboBox<String> userRole = new ComboBox<>();
        userRole.getItems().addAll("Student", "Technician", "Admin");
        userRole.setValue("Student");
        userRole.setMaxWidth(Double.MAX_VALUE);
        userRole.setPrefHeight(38);

        
        Label idLabel = new Label("User ID");
        idLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        
        TextField userID = new TextField();
        userID.setPromptText("Enter your User ID");
        userID.setPrefHeight(38);

       
        Label passLabel = new Label("Password");
        passLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));
        
        PasswordField userPassword = new PasswordField();
        userPassword.setPromptText("Enter your Password");
        userPassword.setPrefHeight(38);

        
        Button loginButton = new Button("Login");
        loginButton.setMaxWidth(Double.MAX_VALUE);
        loginButton.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        loginButton.setStyle(
            "-fx-background-color: " + GREEN + "; " +
            "-fx-text-fill: white; " +
            "-fx-padding: 10 20; " +
            "-fx-background-radius: 7; " +
            "-fx-cursor: hand;"
        );

        
        Label message = new Label();
        message.setFont(Font.font("Arial", FontWeight.BOLD, 13));
        message.setMaxWidth(Double.MAX_VALUE); 
        message.setAlignment(Pos.CENTER); 
        LoginValidation validation = new LoginValidation();

        
        loginButton.setOnAction(e -> {
            String role = userRole.getValue();
            String userId = userID.getText();
            String password = userPassword.getText();

            if (userId.isEmpty() || password.isEmpty()) {
                message.setText("Please enter your User ID and Password.");
                message.setStyle("-fx-text-fill: #dc2626;");
            } else if (validation.checkLogin(role, userId, password)) {
                message.setText(role + " Login Successful!");
                message.setStyle("-fx-text-fill: " + GREEN + ";");
            } else {
                message.setText("Invalid User ID or Password.");
                message.setStyle("-fx-text-fill: #dc2626;");
            }
        });

        formCard.getChildren().addAll(
            formTitle,
            roleLabel, userRole,
            idLabel, userID,
            passLabel, userPassword,
            loginButton,
            message
        );

        
        VBox centerContainer = new VBox(formCard);
        centerContainer.setAlignment(Pos.CENTER);
        centerContainer.setPadding(new Insets(30));
        root.setCenter(centerContainer);

        
        Label footer = new Label("International Islamic University Malaysia (IIUM)");
        footer.setPadding(new Insets(12));
        footer.setTextFill(Color.GRAY);
        footer.setFont(Font.font("Arial", 11));
        
        HBox footerBox = new HBox(footer);
        footerBox.setAlignment(Pos.CENTER);
        footerBox.setStyle("-fx-background-color: white;");
        root.setBottom(footerBox);

        Scene scene = new Scene(root, 580, 580);
        stage.setTitle("Hostel Maintenance & Complaint System - Login");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}