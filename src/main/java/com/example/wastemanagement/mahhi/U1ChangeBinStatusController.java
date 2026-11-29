package com.example.wastemanagement.mahhi;

import javafx.event.ActionEvent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class U1ChangeBinStatusController
{
    @javafx.fxml.FXML
    private TableView<SmartBin> changeBinStatusTableView;
    @javafx.fxml.FXML
    private TableColumn<SmartBin, String> locationTC;
    @javafx.fxml.FXML
    private TableColumn<SmartBin, String> zoneTC;
    @javafx.fxml.FXML
    private ComboBox<String> newStatusComboBox;
    @javafx.fxml.FXML
    private TableColumn<SmartBin, String> statusTC;
    @javafx.fxml.FXML
    private TableColumn<SmartBin, String> binIDTC;

    @javafx.fxml.FXML
    public void initialize() {
        binIDTC.setCellValueFactory(new PropertyValueFactory<>("binId"));
        zoneTC.setCellValueFactory(new PropertyValueFactory<>("zone"));
        locationTC.setCellValueFactory(new PropertyValueFactory<>("location"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));

        newStatusComboBox.getItems().addAll("Active", "Inactive", "Under Maintenance");
    }

    @javafx.fxml.FXML
    public void backButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void statusChangeSaveButtonOA(ActionEvent actionEvent) {
    }
}