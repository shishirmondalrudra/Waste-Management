package com.example.wastemanagement.reham_2330814.ui;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class SupervisorDashboardController {

    @FXML
    private void openCollectionSchedule() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/cse213project/ViewCollectionSchedule.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = new Stage();
            stage.setTitle("Collection Schedule");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void manageTeams() {

        try {

            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/com/example/cse213project/ManageTeams.fxml")
            );

            Scene scene = new Scene(loader.load());

            Stage stage = new Stage();
            stage.setTitle("Manage Teams");
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    @FXML
    private void assignRoutes() {
        showMessage("Assign Routes",
                "Route Assignment selected.");
    }

    @FXML
    private void assignTasks() {
        showMessage("Assign Tasks",
                "Task Assignment selected.");
    }

    @FXML
    private void monitorVehicles() {
        showMessage("Monitor Vehicles",
                "Vehicle Monitoring selected.");
    }

    @FXML
    private void updateCollectionStatus() {
        showMessage("Collection Status",
                "Update Collection Status selected.");
    }

    @FXML
    private void manageComplaints() {
        showMessage("Manage Complaints",
                "Complaint Management selected.");
    }

    @FXML
    private void generateReport() {
        showMessage("Generate Report",
                "Report Generation selected.");
    }

    private void showMessage(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}