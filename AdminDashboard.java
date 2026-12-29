/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.testmaven;

/**
 *
 * @author marry
 */
/*
 * Core UI and save/clear logic written by me.
 * AI helped with: lambdas and empty-field validation.
 */


import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AdminDashboard extends Application {

    private GridPane recordsTable;
    private int rowCount = 1;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        Text title = new Text("Admin Dashboard");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        title.setFill(Color.DARKGREEN);

        TextField txtId = new TextField();
        TextField txtName = new TextField();
        TextField txtDesc = new TextField();

        ComboBox<String> cbTech = new ComboBox<>();
        cbTech.getItems().addAll("Ali", "Ahmad", "Sami");

        ComboBox<String> cbStatus = new ComboBox<>();
        cbStatus.getItems().addAll("Pending", "In Progress", "Completed");

        ComboBox<String> cbPriority = new ComboBox<>();
        cbPriority.getItems().addAll("Low", "Medium", "High");

        GridPane form = new GridPane();
        form.setVgap(10);
        form.setHgap(10);
        form.setAlignment(Pos.CENTER);

        form.add(new Label("Complaint ID:"), 0, 0); form.add(txtId, 1, 0);
        form.add(new Label("Student Name:"), 0, 1); form.add(txtName, 1, 1);
        form.add(new Label("Description:"), 0, 2); form.add(txtDesc, 1, 2);
        form.add(new Label("Technician:"), 0, 3); form.add(cbTech, 1, 3);
        form.add(new Label("Status:"), 0, 4); form.add(cbStatus, 1, 4);
        form.add(new Label("Priority:"), 0, 5); form.add(cbPriority, 1, 5);

        Button btnSave = new Button("Save");
        Button btnClear = new Button("Clear");
        btnSave.setStyle("-fx-background-color: #2E7D32; -fx-text-fill: white;");
        btnClear.setStyle("-fx-background-color: #66BB6A; -fx-text-fill: white;");
        //Colour codes(AI)

        Text msgText = new Text();//(AI)
        
        recordsTable = new GridPane();
        recordsTable.setVgap(5);
        recordsTable.setHgap(15);
        addHeaders();

        HBox btnRow = new HBox(10, btnSave, btnClear);
        btnRow.setAlignment(Pos.CENTER);

        VBox root = new VBox(15, title, form, btnRow, msgText, new Label("Saved Records:"), recordsTable);
        root.setAlignment(Pos.TOP_CENTER);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #E8F5E9;");

        // lambda + empty-field validation(AI)
        btnSave.setOnAction(e -> {
            if (txtId.getText().isEmpty() || txtName.getText().isEmpty() || txtDesc.getText().isEmpty()
                    || cbTech.getValue() == null || cbStatus.getValue() == null || cbPriority.getValue() == null) {
                msgText.setFill(Color.FIREBRICK);
                msgText.setText("Please fill in all fields.");
                return;
            }

            recordsTable.add(new Label(txtId.getText()), 0, rowCount);
            recordsTable.add(new Label(txtName.getText()), 1, rowCount);
            recordsTable.add(new Label(txtDesc.getText()), 2, rowCount);
            recordsTable.add(new Label(cbTech.getValue()), 3, rowCount);
            recordsTable.add(new Label(cbStatus.getValue()), 4, rowCount);
            recordsTable.add(new Label(cbPriority.getValue()), 5, rowCount);
            rowCount++;

            msgText.setFill(Color.GREEN);
            msgText.setText("Record saved.");
        });
        
        btnClear.setOnAction(e -> {
            txtId.clear();
            txtName.clear();
            txtDesc.clear();
            cbTech.setValue(null);
            cbStatus.setValue(null);
            cbPriority.setValue(null);
          //(AI)
            msgText.setText("");
        });

        primaryStage.setTitle("Admin Dashboard");
        primaryStage.setScene(new Scene(root, 700, 480));
        primaryStage.show();
    }

    private void addHeaders() {
        recordsTable.add(new Label("ID"), 0, 0);
        recordsTable.add(new Label("Name"), 1, 0);
        recordsTable.add(new Label("Description"), 2, 0);
        recordsTable.add(new Label("Tech"), 3, 0);
        recordsTable.add(new Label("Status"), 4, 0);
        recordsTable.add(new Label("Priority"), 5, 0);
    }
}