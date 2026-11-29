package com.example.wastemanagement.reham_2330814.ui;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.util.Optional;

public class ManageTeamsController {

    @FXML
    private TableView<FeatureRecord> recordsTable;

    @FXML
    private TableColumn<FeatureRecord, String> idColumn;

    @FXML
    private TableColumn<FeatureRecord, String> nameColumn;

    @FXML
    private TableColumn<FeatureRecord, String> statusColumn;

    private ObservableList<FeatureRecord> teamList =
            FXCollections.observableArrayList();

    @FXML
    public void initialize() {

        idColumn.setCellValueFactory(
                new PropertyValueFactory<>("id"));

        nameColumn.setCellValueFactory(
                new PropertyValueFactory<>("name"));

        statusColumn.setCellValueFactory(
                new PropertyValueFactory<>("status"));

        teamList.add(new FeatureRecord("T001", "Team Alpha", "Active"));
        teamList.add(new FeatureRecord("T002", "Team Beta", "Active"));
        teamList.add(new FeatureRecord("T003", "Team Gamma", "Inactive"));

        recordsTable.setItems(teamList);
    }

    @FXML
    private void addRecord() {

        String id = getInput("Add Team", "Enter Team ID:");
        if (id == null || id.trim().isEmpty()) return;

        String name = getInput("Add Team", "Enter Team Name:");
        if (name == null || name.trim().isEmpty()) return;

        String status = getInput("Add Team", "Enter Team Status:");
        if (status == null || status.trim().isEmpty()) return;

        teamList.add(new FeatureRecord(
                id.trim(), name.trim(), status.trim()));

        showAlert("Success", "Team added successfully!");
    }

    @FXML
    private void editRecord() {

        FeatureRecord selected = recordsTable.getSelectionModel()
                .getSelectedItem();

        if (selected == null) {
            showAlert("Warning", "Please select a team first.");
            return;
        }

        String name = getInput("Edit Team", "Enter new Team Name:");

        if (name == null || name.trim().isEmpty()) return;

        String status = getInput("Edit Team", "Enter new Team Status:");

        if (status == null || status.trim().isEmpty()) return;

        selected.setName(name.trim());
        selected.setStatus(status.trim());

        recordsTable.refresh();

        showAlert("Success", "Team updated successfully!");
    }

    @FXML
    private void deleteRecord() {

        FeatureRecord selected = recordsTable.getSelectionModel()
                .getSelectedItem();

        if (selected == null) {
            showAlert("Warning", "Please select a team first.");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Delete Team");
        alert.setHeaderText(null);
        alert.setContentText("Are you sure you want to delete this team?");

        Optional<ButtonType> result = alert.showAndWait();

        if (result.isPresent() &&
                result.get() == ButtonType.OK) {

            teamList.remove(selected);

            showAlert("Success", "Team deleted successfully!");
        }
    }

    private String getInput(String title, String message) {

        TextInputDialog dialog = new TextInputDialog();

        dialog.setTitle(title);
        dialog.setHeaderText(message);
        dialog.setContentText("Enter value:");

        Optional<String> result = dialog.showAndWait();

        if (!result.isPresent() || result.get().trim().isEmpty()) {
            return null;
        }
        return result.get().trim();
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

        Stage stage = (Stage) recordsTable.getScene().getWindow();

        stage.close();
    }
}