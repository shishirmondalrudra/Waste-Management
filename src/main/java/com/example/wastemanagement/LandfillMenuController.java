package com.example.wastemanagement;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;

public class LandfillMenuController {

    @FXML
    private Button btnGoal1;

    @FXML
    private Button btnGoal2;

    @FXML
    private Button btnClose;

    @FXML
    public void onOpenGoal1Action(ActionEvent event) {
        openWindow("/view/landfill-capacity.fxml", "Landfill Engineer - Landfill Capacity Monitoring");
    }

    @FXML
    public void onOpenGoal2Action(ActionEvent event) {
        openWindow("/view/incoming-waste.fxml", "Landfill Engineer - Incoming Waste Management");
    }

    @FXML
    public void onCloseAction(ActionEvent event) {
        Stage stage = (Stage) btnClose.getScene().getWindow();
        stage.close();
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
