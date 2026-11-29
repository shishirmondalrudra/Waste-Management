package com.example.wastemanagement;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class WelcomeController {

    @FXML
    private Button btnBusinessOwner;

    @FXML
    private Button btnLandfillEngineer;

    @FXML
    public void onBusinessOwnerAction(ActionEvent event) {
        openWindow("/view/business-menu.fxml", "Business Owner - Goals Menu");
    }

    @FXML
    public void onLandfillEngineerAction(ActionEvent event) {
        openWindow("/view/landfill-menu.fxml", "Landfill Engineer - Goals Menu");
    }

    private void openWindow(String fxmlPath, String title) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();
            Stage stage = new Stage();
            stage.setTitle(title);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
