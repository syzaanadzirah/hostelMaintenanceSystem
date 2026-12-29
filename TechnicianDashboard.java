/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.testmaven;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class TechnicianDashboard extends Application {

    private TableView<ComplaintRow> table;
    private ObservableList<ComplaintRow> complaints;

    private Label totalLabel;
    private Label progressLabel;
    private Label resolvedLabel;

    private static final String GREEN = "#176B55";
    private static final String DARK_GREEN = "#145744";
    private static final String LIGHT_GREEN = "#E8F3EF";
    private static final String PAGE_BG = "#F4F7F6";

    @Override
    public void start(Stage stage) {

        // SAMPLE COMPLAINT DATA
        complaints = FXCollections.observableArrayList(
            new ComplaintRow("C001", "Electrical",
                "Broken light", "D5.1C",
                "23/12/2026", "Received"),

            new ComplaintRow("C002", "Plumbing",
                "Water leakage", "A3.2B",
                "23/12/2026", "In Progress"),

            new ComplaintRow("C003", "Furniture",
                "Broken chair", "B2.1A",
                "22/12/2026", "Resolved"),

            new ComplaintRow("C004", "Electrical",
                "Faulty fan", "D4.2C",
                "22/12/2026", "Submitted")
        );

        // MAIN LAYOUT
        BorderPane root = new BorderPane();
        root.setStyle(
            "-fx-background-color: " + PAGE_BG + ";"
        );

        // GREEN HEADER
        VBox header = new VBox(5);
        header.setPadding(
            new Insets(22, 38, 22, 38)
        );

        header.setStyle(
            "-fx-background-color: " + GREEN + ";"
        );

        Label systemTitle = new Label(
            "HOSTEL MAINTENANCE SYSTEM"
        );

        systemTitle.setFont(
            Font.font("Arial", 25)
        );

        systemTitle.setTextFill(Color.WHITE);

        systemTitle.setStyle(
            "-fx-font-weight: bold;"
        );

        Label pageSubtitle = new Label(
            "Technician Dashboard"
        );

        pageSubtitle.setFont(
            Font.font("Arial", 15)
        );

        pageSubtitle.setTextFill(
            Color.web("#E1F0EA")
        );

        header.getChildren().addAll(
            systemTitle,
            pageSubtitle
        );

        root.setTop(header);

        // MAIN WHITE PANEL
        VBox content = new VBox(18);

        content.setPadding(
            new Insets(28)
        );

        content.setMaxWidth(1200);

        content.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 16;" +
            "-fx-border-color: #E4EBE8;" +
            "-fx-border-radius: 16;"
        );

        // DASHBOARD TITLE
        Label title = new Label(
            "Technician Dashboard"
        );

        title.setFont(
            Font.font("Arial", 25)
        );

        title.setTextFill(
            Color.web(DARK_GREEN)
        );

        title.setStyle(
            "-fx-font-weight: bold;"
        );

        Label welcome = new Label(
            "Welcome! Manage your assigned maintenance complaints."
        );

        welcome.setFont(
            Font.font("Arial", 14)
        );

        welcome.setTextFill(
            Color.web("#66736E")
        );

        // SUMMARY CARDS
        HBox cards = new HBox(15);

        cards.setAlignment(
            Pos.CENTER_LEFT
        );

        totalLabel = new Label("0");
        progressLabel = new Label("0");
        resolvedLabel = new Label("0");

        VBox totalCard = createCard(
            "Total Complaints",
            totalLabel
        );

        VBox progressCard = createCard(
            "In Progress",
            progressLabel
        );

        VBox resolvedCard = createCard(
            "Resolved",
            resolvedLabel
        );

        HBox.setHgrow(
            totalCard, Priority.ALWAYS
        );

        HBox.setHgrow(
            progressCard, Priority.ALWAYS
        );

        HBox.setHgrow(
            resolvedCard, Priority.ALWAYS
        );

        cards.getChildren().addAll(
            totalCard,
            progressCard,
            resolvedCard
        );

        // DIVIDER
        Separator separator = new Separator();

        // ASSIGNED COMPLAINTS TABLE
        Label tableTitle = new Label(
            "Assigned Complaints"
        );

        tableTitle.setFont(
            Font.font("Arial", 19)
        );

        tableTitle.setTextFill(
            Color.web(DARK_GREEN)
        );

        tableTitle.setStyle(
            "-fx-font-weight: bold;"
        );

        table = new TableView<>();

        table.setItems(complaints);

        table.setColumnResizePolicy(
            TableView.CONSTRAINED_RESIZE_POLICY
        );

        table.setPrefHeight(270);
        table.setMinHeight(220);

        table.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #DDE6E2;" +
            "-fx-border-radius: 8;" +
            "-fx-background-radius: 8;"
        );

        // COMPLAINT ID COLUMN
        TableColumn<ComplaintRow, String> idCol =
            new TableColumn<>("Complaint ID");

        idCol.setCellValueFactory(
            data -> data.getValue().complaintIdProperty()
        );

        // CATEGORY COLUMN
        TableColumn<ComplaintRow, String> categoryCol =
            new TableColumn<>("Category");

        categoryCol.setCellValueFactory(
            data -> data.getValue().categoryProperty()
        );

        // DESCRIPTION COLUMN
        TableColumn<ComplaintRow, String> descriptionCol =
            new TableColumn<>("Description");

        descriptionCol.setCellValueFactory(
            data -> data.getValue().descriptionProperty()
        );

        // ROOM CODE COLUMN
        TableColumn<ComplaintRow, String> roomCol =
            new TableColumn<>("Room Code");

        roomCol.setCellValueFactory(
            data -> data.getValue().roomCodeProperty()
        );

        // DATE COLUMN
        TableColumn<ComplaintRow, String> dateCol =
            new TableColumn<>("Date");

        dateCol.setCellValueFactory(
            data -> data.getValue().dateProperty()
        );

        // STATUS COLUMN
        TableColumn<ComplaintRow, String> statusCol =
            new TableColumn<>("Status");

        statusCol.setCellValueFactory(
            data -> data.getValue().statusProperty()
        );

        table.getColumns().addAll(
            idCol,
            categoryCol,
            descriptionCol,
            roomCol,
            dateCol,
            statusCol
        );

        // UPDATE COMPLAINT STATUS
        Label updateTitle = new Label(
            "Update Complaint Status"
        );

        updateTitle.setFont(
            Font.font("Arial", 19)
        );

        updateTitle.setTextFill(
            Color.web(DARK_GREEN)
        );

        updateTitle.setStyle(
            "-fx-font-weight: bold;"
        );

        Label instruction = new Label(
            "Select a complaint from the table and choose its new status."
        );

        instruction.setTextFill(
            Color.web("#66736E")
        );

        instruction.setFont(
            Font.font("Arial", 13)
        );

        ComboBox<String> statusBox =
            new ComboBox<>();

        statusBox.setItems(
            FXCollections.observableArrayList(
                "Submitted",
                "Received",
                "In Progress",
                "Resolved"
            )
        );

        statusBox.setPromptText(
            "Select new status"
        );

        statusBox.setPrefWidth(260);
        statusBox.setPrefHeight(40);

        statusBox.setStyle(
            "-fx-background-color: white;" +
            "-fx-border-color: #C9D8D1;" +
            "-fx-border-radius: 5;" +
            "-fx-background-radius: 5;" +
            "-fx-font-size: 13px;"
        );

        // UPDATE BUTTON
        Button updateBtn = new Button(
            "Update Status"
        );

        updateBtn.setPrefHeight(40);

        updateBtn.setStyle(
            "-fx-background-color: " + GREEN + ";" +
            "-fx-text-fill: white;" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 0 22;" +
            "-fx-background-radius: 6;" +
            "-fx-cursor: hand;"
        );

        // BUTTON HOVER EFFECT
        updateBtn.setOnMouseEntered(e -> {

            updateBtn.setStyle(
                "-fx-background-color: " + DARK_GREEN + ";" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 0 22;" +
                "-fx-background-radius: 6;" +
                "-fx-cursor: hand;"
            );

        });

        updateBtn.setOnMouseExited(e -> {

            updateBtn.setStyle(
                "-fx-background-color: " + GREEN + ";" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 0 22;" +
                "-fx-background-radius: 6;" +
                "-fx-cursor: hand;"
            );

        });

        // UPDATE BUTTON FUNCTION
        updateBtn.setOnAction(e -> {

            ComplaintRow selected =
                table.getSelectionModel()
                    .getSelectedItem();

            String newStatus = statusBox.getValue();

            if (selected == null || newStatus == null) {

                showMessage(
                    "Please select a complaint and a new status."
                );

            } else {

                selected.setStatus(newStatus);

                table.refresh();

                updateSummary();

                showMessage(
                    "Complaint status updated successfully!"
                );

                statusBox.setValue(null);
            }

        });

        // UPDATE STATUS LAYOUT
        HBox updateBox = new HBox(12);

        updateBox.setAlignment(
            Pos.CENTER_LEFT
        );

        updateBox.getChildren().addAll(
            statusBox,
            updateBtn
        );

        // ADD ALL CONTENT
        content.getChildren().addAll(
            title,
            welcome,
            cards,
            separator,
            tableTitle,
            table,
            updateTitle,
            instruction,
            updateBox
        );

        // CENTRE CONTENT
        StackPane panelHolder =
            new StackPane(content);

        panelHolder.setPadding(
            new Insets(28, 35, 28, 35)
        );

        panelHolder.setAlignment(
            Pos.TOP_CENTER
        );

        // SCROLL PANE
        ScrollPane scrollPane =
            new ScrollPane(panelHolder);

        scrollPane.setFitToWidth(true);

        scrollPane.setStyle(
            "-fx-background: " + PAGE_BG + ";" +
            "-fx-background-color: " + PAGE_BG + ";" +
            "-fx-border-color: transparent;"
        );

        root.setCenter(scrollPane);

        // UPDATE SUMMARY
        updateSummary();

        // SCENE AND STAGE
        Scene scene = new Scene(
            root, 1100, 760
        );

        stage.setTitle(
            "Technician Dashboard - IIUM"
        );

        stage.setMinWidth(850);
        stage.setMinHeight(650);

        stage.setScene(scene);
        stage.show();
    }

    // CREATE SUMMARY CARDS
    private VBox createCard(
        String heading,
        Label value
    ) {

        Label cardTitle = new Label(
            heading
        );

        cardTitle.setFont(
            Font.font("Arial", 14)
        );

        cardTitle.setTextFill(
            Color.web("#52635C")
        );

        value.setFont(
            Font.font("Arial", 28)
        );

        value.setTextFill(
            Color.web(GREEN)
        );

        value.setStyle(
            "-fx-font-weight: bold;"
        );

        VBox card = new VBox(
            12,
            cardTitle,
            value
        );

        card.setPadding(
            new Insets(18)
        );

        card.setMinHeight(95);
        card.setPrefWidth(220);
        card.setMaxWidth(Double.MAX_VALUE);

        card.setStyle(
            "-fx-background-color: " + LIGHT_GREEN + ";" +
            "-fx-background-radius: 10;" +
            "-fx-border-color: #D6E8DF;" +
            "-fx-border-radius: 10;"
        );

        return card;
    }

    // UPDATE SUMMARY NUMBERS
    private void updateSummary() {

        int total = complaints.size();

        long progress = complaints.stream()
            .filter(c ->
                c.getStatus().equals("In Progress")
            )
            .count();

        long resolved = complaints.stream()
            .filter(c ->
                c.getStatus().equals("Resolved")
            )
            .count();

        totalLabel.setText(
            String.valueOf(total)
        );

        progressLabel.setText(
            String.valueOf(progress)
        );

        resolvedLabel.setText(
            String.valueOf(resolved)
        );
    }

    // DISPLAY MESSAGE
    private void showMessage(String message) {

        Alert alert = new Alert(
            Alert.AlertType.INFORMATION
        );

        alert.setTitle(
            "Hostel Maintenance System"
        );

        alert.setHeaderText(null);

        alert.setContentText(message);

        alert.showAndWait();
    }

    public static void main(String[] args) {

        launch(args);

    }
}

// COMPLAINT DATA CLASS
class ComplaintRow {

    private final javafx.beans.property.SimpleStringProperty complaintId;
    private final javafx.beans.property.SimpleStringProperty category;
    private final javafx.beans.property.SimpleStringProperty description;
    private final javafx.beans.property.SimpleStringProperty roomCode;
    private final javafx.beans.property.SimpleStringProperty date;
    private final javafx.beans.property.SimpleStringProperty status;

    public ComplaintRow(
        String id,
        String category,
        String description,
        String roomCode,
        String date,
        String status
    ) {

        this.complaintId =
            new javafx.beans.property.SimpleStringProperty(id);

        this.category =
            new javafx.beans.property.SimpleStringProperty(category);

        this.description =
            new javafx.beans.property.SimpleStringProperty(description);

        this.roomCode =
            new javafx.beans.property.SimpleStringProperty(roomCode);

        this.date =
            new javafx.beans.property.SimpleStringProperty(date);

        this.status =
            new javafx.beans.property.SimpleStringProperty(status);
    }

    public javafx.beans.property.StringProperty complaintIdProperty() {
        return complaintId;
    }

    public javafx.beans.property.StringProperty categoryProperty() {
        return category;
    }

    public javafx.beans.property.StringProperty descriptionProperty() {
        return description;
    }

    public javafx.beans.property.StringProperty roomCodeProperty() {
        return roomCode;
    }

    public javafx.beans.property.StringProperty dateProperty() {
        return date;
    }

    public javafx.beans.property.StringProperty statusProperty() {
        return status;
    }

    public String getStatus() {
        return status.get();
    }

    public void setStatus(String newStatus) {
        status.set(newStatus);
    }
}
