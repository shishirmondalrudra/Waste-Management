package com.example.wastemanagement.reham_2330814.ui;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

public class RecyclingManagerController {

    @FXML
    private void viewRecyclingRequests() {
        showMessage("Recycling Requests",
                "View Recycling Requests selected.");
    }

    @FXML
    private void manageInventory() {
        showMessage("Manage Inventory",
                "Inventory Management selected.");
    }

    @FXML
    private void updateRecyclingStatus() {
        showMessage("Update Recycling Status",
                "Recycling Status Update selected.");
    }

    @FXML
    private void generateRecyclingReport() {
        showMessage("Generate Report",
                "Recycling Report Generation selected.");
    }

    @FXML
    private void handleLogout() {
        Stage stage = (Stage) javafx.stage.Window.getWindows()
                .stream()
                .filter(window -> window.isShowing())
                .findFirst()
                .orElse(null);

        if (stage != null) {
            stage.close();
        }
    }

    private void showMessage(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}