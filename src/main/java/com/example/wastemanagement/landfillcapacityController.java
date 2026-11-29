package com.example.wastemanagement;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class landfillcapacityController {

    @FXML
    private ComboBox<String> cbZoneFilter;

    @FXML
    private ComboBox<String> cbStatusFilter;

    @FXML
    private Button btnApplyFilter;

    @FXML
    private Button btnResetFilter;

    @FXML
    private TableView<LandfillZone> tvZones;

    @FXML
    private TableColumn<LandfillZone, String> colZoneId;

    @FXML
    private TableColumn<LandfillZone, String> colZoneName;

    @FXML
    private TableColumn<LandfillZone, Double> colTotalCap;

    @FXML
    private TableColumn<LandfillZone, Double> colOccupiedCap;

    @FXML
    private TableColumn<LandfillZone, Double> colRemainingCap;

    @FXML
    private TableColumn<LandfillZone, String> colStatus;

    private ObservableList<LandfillZone> displayedZones = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colZoneId.setCellValueFactory(new PropertyValueFactory<>("zoneId"));
        colZoneName.setCellValueFactory(new PropertyValueFactory<>("zoneName"));
        colTotalCap.setCellValueFactory(new PropertyValueFactory<>("totalCapacity"));
        colOccupiedCap.setCellValueFactory(new PropertyValueFactory<>("occupiedCapacity"));
        colRemainingCap.setCellValueFactory(new PropertyValueFactory<>("remainingCapacity"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("capacityStatus"));

        cbStatusFilter.setItems(FXCollections.observableArrayList(
                "All Statuses", "Normal", "Warning"
        ));
        cbStatusFilter.setValue("All Statuses");

        loadAllZones();
    }

    private void loadAllZones() {
        List<LandfillZone> allZones = LandfillEngineer.openCapacityDashboard();
        displayedZones.clear();
        displayedZones.addAll(allZones);
        tvZones.setItems(displayedZones);

        ObservableList<String> zoneOptions = FXCollections.observableArrayList();
        zoneOptions.add("All Zones");
        for (LandfillZone z : allZones) {
            zoneOptions.add(z.getZoneId() + " (" + z.getZoneName() + ")");
        }
        cbZoneFilter.setItems(zoneOptions);
        cbZoneFilter.setValue("All Zones");
    }

    @FXML
    public void onApplyFilterAction(ActionEvent event) {
        String selectedZone = cbZoneFilter.getValue();
        String selectedStatus = cbStatusFilter.getValue();

        List<LandfillZone> allZones = LandfillEngineer.openCapacityDashboard();
        displayedZones.clear();

        for (LandfillZone z : allZones) {
            boolean matchZone = selectedZone == null || "All Zones".equalsIgnoreCase(selectedZone)
                    || selectedZone.startsWith(z.getZoneId());
            boolean matchStatus = selectedStatus == null || "All Statuses".equalsIgnoreCase(selectedStatus)
                    || z.getCapacityStatus().equalsIgnoreCase(selectedStatus);

            if (matchZone && matchStatus) {
                displayedZones.add(z);
            }
        }
    }

    @FXML
    public void onResetFilterAction(ActionEvent event) {
        cbZoneFilter.setValue("All Zones");
        cbStatusFilter.setValue("All Statuses");
        List<LandfillZone> allZones = LandfillEngineer.openCapacityDashboard();
        displayedZones.clear();
        displayedZones.addAll(allZones);
    }
}