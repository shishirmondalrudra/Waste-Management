package com.example.wastemanagement.mahhi;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

public class U2CreateMaintenanceRecordController
{
    @javafx.fxml.FXML
    private DatePicker maintenanceDateDP;
    @javafx.fxml.FXML
    private ComboBox<String> maintenanceTypeComboBox;
    @javafx.fxml.FXML
    private TextField binIDTF;

    @javafx.fxml.FXML
    public void initialize() {
        maintenanceTypeComboBox.getItems().addAll("Repair", "Cleaning", "Sensor Failure");
    }

    @javafx.fxml.FXML
    public void backButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearMaintenanceRecordButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void submitMaintenanceRecordButtonOA(ActionEvent actionEvent) {
    }
}