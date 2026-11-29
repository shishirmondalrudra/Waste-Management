package com.example.wastemanagement.mahhi;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class U1ViewManageSmartBinsController
{
    @javafx.fxml.FXML
    private TableColumn<SmartBin, String> locationTC;
    @javafx.fxml.FXML
    private TableColumn<SmartBin, String> zoneTC;
    @javafx.fxml.FXML
    private TableColumn<SmartBin, String> statusTC;
    @javafx.fxml.FXML
    private TableView<SmartBin> manageSmartBinTableView;
    @javafx.fxml.FXML
    private TextField searchBinIDTF;
    @javafx.fxml.FXML
    private Button resetFilterButtonOA1;
    @javafx.fxml.FXML
    private Button filterButtonOA;
    @javafx.fxml.FXML
    private ComboBox<String> filterByZoneComboBox;
    @javafx.fxml.FXML
    private TableColumn<SmartBin, String> binIDTC;

    @javafx.fxml.FXML
    public void initialize() {
        binIDTC.setCellValueFactory(new PropertyValueFactory<>("binId"));
        zoneTC.setCellValueFactory(new PropertyValueFactory<>("zone"));
        locationTC.setCellValueFactory(new PropertyValueFactory<>("location"));
        statusTC.setCellValueFactory(new PropertyValueFactory<>("status"));

    }

    @javafx.fxml.FXML
    public void searchButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearSearchButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void resetFilterButtonOA(ActionEvent actionEvent) {
    }
}