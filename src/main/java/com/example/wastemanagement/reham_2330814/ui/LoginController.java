package com.example.wastemanagement.reham_2330814.ui;

import com.example.wastemanagement.reham_2330814.model.RecyclingCenterManager;
import com.example.wastemanagement.reham_2330814.model.User;
import com.example.wastemanagement.reham_2330814.model.WasteCollectionSupervisor;
import com.example.wastemanagement.reham_2330814.service.AuthenticationService;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    private final AuthenticationService authenticationService =
            new AuthenticationService();

    @FXML
    private void handleLogin() {

        String email = emailField.getText();
        String password = passwordField.getText();

        User user = authenticationService.login(email, password);

        if (user == null) {
            messageLabel.setText("Invalid email or password!");
            return;
        }

        if (user instanceof WasteCollectionSupervisor) {
            openDashboard("/com/example/cse213project/SupervisorDashboard.fxml");

        } else if (user instanceof RecyclingCenterManager) {
            openDashboard("/com/example/cse213project/RecyclingManager.fxml");
        }
    }

    private void openDashboard(String fxmlPath) {

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource(fxmlPath)
            );

            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(root));
            stage.setTitle("Waste Management System");
            stage.show();

            Stage loginStage = (Stage) emailField.getScene().getWindow();
            loginStage.close();

        } catch (IOException e) {
            e.printStackTrace();
            messageLabel.setText("Unable to open dashboard!");
        }
    }
}