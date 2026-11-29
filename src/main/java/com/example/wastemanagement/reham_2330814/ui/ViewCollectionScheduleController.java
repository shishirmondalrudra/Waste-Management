package com.example.wastemanagement.reham_2330814.ui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextInputDialog;
import javafx.stage.Stage;

import java.util.Optional;

public class ViewCollectionScheduleController {

    @FXML
    private TableView<ObservableList<String>> scheduleTable;

    @FXML
    private TableColumn<ObservableList<String>, String> collectionIdColumn;

    @FXML
    private TableColumn<ObservableList<String>, String> areaColumn;

    @FXML
    private TableColumn<ObservableList<String>, String> dateColumn;

    @FXML
    private TableColumn<ObservableList<String>, String> timeColumn;

    @FXML
    private TableColumn<ObservableList<String>, String> teamColumn;

    @FXML
    private TableColumn<ObservableList<String>, String> statusColumn;

    private final ObservableList<ObservableList<String>> data =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        collectionIdColumn.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().get(0)));

        areaColumn.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().get(1)));

        dateColumn.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().get(2)));

        timeColumn.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().get(3)));

        teamColumn.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().get(4)));

        statusColumn.setCellValueFactory(
                cell -> new javafx.beans.property.SimpleStringProperty(cell.getValue().get(5)));

        data.add(FXCollections.observableArrayList(
                "C001", "Zone A", "28-11-2026", "09:00 AM", "Team 1", "Pending"));

        data.add(FXCollections.observableArrayList(
                "C002", "Zone B", "29-11-2026", "10:00 AM", "Team 2", "Completed"));

        data.add(FXCollections.observableArrayList(
                "C003", "Zone C", "30-11-2026", "11:00 AM", "Team 3", "Pending"));

        scheduleTable.setItems(data);
    }

    @FXML
    private void addSchedule() {

        String id = getInput("Collection ID", "Enter Collection ID:");
        if (id == null) return;

        for (ObservableList<String> row : data) {
            if (row.get(0).equalsIgnoreCase(id)) {
                showAlert("Error", "This Collection ID already exists.");
                return;
            }
        }

        String area = getInput("Area", "Enter Collection Area:");
        if (area == null) return;

        String date = getInput("Date", "Enter Date (DD-MM-YYYY):");
        if (date == null) return;

        String time = getInput("Time", "Enter Collection Time:");
        if (time == null) return;

        String team = getInput("Team", "Enter Team Name:");
        if (team == null) return;

        String status = getInput("Status", "Enter Status (Pending/Completed):");
        if (status == null) return;

        data.add(FXCollections.observableArrayList(
                id, area, date, time, team, status));

        scheduleTable.refresh();

        showAlert("Success", "New Collection Schedule Added Successfully!");
    }

    private String getInput(String title, String message) {

        TextInputDialog dialog = new TextInputDialog();

        dialog.setTitle(title);
        dialog.setHeaderText(message);
        dialog.setContentText("Enter value:");

        Optional<String> result = dialog.showAndWait();

        if (!result.isPresent()) {
            return null;
        }

        String value = result.get().trim();

        if (value.length() == 0) {
            return null;
        }

        return value;
    }


    private void showAlert(String title, String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void goBack() {

        Stage stage = (Stage) scheduleTable.getScene().getWindow();
        stage.close();
    }
}