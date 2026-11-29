package com.example.wastemanagement.mahhi;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class U1RegisterSmartBinController
{
    @javafx.fxml.FXML
    private TextField locationTF;
    @javafx.fxml.FXML
    private ComboBox<String> zoneComboBox;
    @javafx.fxml.FXML
    private ComboBox<String> statusComboBox;
    @javafx.fxml.FXML
    private TextField binIDTF;


    @javafx.fxml.FXML
    public void initialize() {
        zoneComboBox.getItems().addAll("Mirpur 10", "Mirpur 2", "Mirpur 1");
        statusComboBox.getItems().addAll("Active", "Inactive", "Under Maintenance");
    }

    @javafx.fxml.FXML
    public void backButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void submitButtonOA(ActionEvent actionEvent) {
    }
}