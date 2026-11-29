package com.example.wastemanagement;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.List;

public class incomingwasteController {

    @FXML
    private TextField tfTruckId;

    @FXML
    private ComboBox<String> cbIncomingWasteType;

    @FXML
    private TextField tfIncomingWasteQuantity;

    @FXML
    private DatePicker dpArrivalDate;

    @FXML
    private CheckBox cbWeighbridgeVerified;

    @FXML
    private Button btnRecordWaste;

    @FXML
    private Button btnClearForm;

    @FXML
    private Label lblRecordStatus;

    @FXML
    private TextArea taRecordedWasteInfo;

    @FXML
    private TableView<IncomingWasteRecord> tvIncomingRecords;

    @FXML
    private TableColumn<IncomingWasteRecord, String> colRecordId;

    @FXML
    private TableColumn<IncomingWasteRecord, String> colTruckId;

    @FXML
    private TableColumn<IncomingWasteRecord, String> colWasteType;

    @FXML
    private TableColumn<IncomingWasteRecord, Double> colQuantity;

    @FXML
    private TableColumn<IncomingWasteRecord, String> colArrivalTime;

    @FXML
    private TextField tfTotalTodayWaste;

    @FXML
    private Button btnCheckTodayWaste;

    private ObservableList<IncomingWasteRecord> wasteRecordsList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        cbIncomingWasteType.setItems(FXCollections.observableArrayList(
                "Municipal Solid Waste", "Construction Debris", "Industrial Non-Hazardous", "Organic Green Waste", "Inert Soil & Sand"
        ));
        dpArrivalDate.setValue(LocalDate.now());

        colRecordId.setCellValueFactory(new PropertyValueFactory<>("recordId"));
        colTruckId.setCellValueFactory(new PropertyValueFactory<>("truckId"));
        colWasteType.setCellValueFactory(new PropertyValueFactory<>("wasteType"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("wasteQuantity"));
        colArrivalTime.setCellValueFactory(new PropertyValueFactory<>("arrivalTime"));

        refreshRecords();
    }

    private void refreshRecords() {
        List<IncomingWasteRecord> records = LandfillEngineer.viewTodaysIncomingWaste();
        wasteRecordsList.clear();
        wasteRecordsList.addAll(records);
        tvIncomingRecords.setItems(wasteRecordsList);

        double total = LandfillEngineer.getTodaysTotalIncomingWaste();
        tfTotalTodayWaste.setText(total + " Tons");
    }

    @FXML
    public void onRecordWasteAction(ActionEvent event) {
        String truckId = tfTruckId.getText();
        String wasteType = cbIncomingWasteType.getValue();
        String quantityStr = tfIncomingWasteQuantity.getText();

        if (truckId == null || truckId.trim().isEmpty() ||
                wasteType == null || quantityStr == null || quantityStr.trim().isEmpty()) {
            lblRecordStatus.setText("Error: All fields are required.");
            return;
        }

        double quantity;
        try {
            quantity = Double.parseDouble(quantityStr.trim());
            if (quantity <= 0) {
                lblRecordStatus.setText("Error: Quantity must be > 0.");
                return;
            }
        } catch (NumberFormatException e) {
            lblRecordStatus.setText("Error: Invalid quantity number.");
            return;
        }

        IncomingWasteRecord record = LandfillEngineer.recordIncomingWaste(truckId.trim(), wasteType, quantity);

        String info = "RECORD CREATED\n" +
                "Record ID: " + record.getRecordId() + "\n" +
                "Truck ID: " + record.getTruckId() + "\n" +
                "Waste Type: " + record.getWasteType() + "\n" +
                "Quantity: " + record.getWasteQuantity() + " Tons\n" +
                "Arrival Time: " + record.getArrivalTime() + "\n" +
                "Verified: " + (cbWeighbridgeVerified.isSelected() ? "Yes" : "No");

        taRecordedWasteInfo.setText(info);
        lblRecordStatus.setText("Waste recorded successfully!");
        refreshRecords();
    }

    @FXML
    public void onClearFormAction(ActionEvent event) {
        tfTruckId.clear();
        cbIncomingWasteType.getSelectionModel().clearSelection();
        tfIncomingWasteQuantity.clear();
        dpArrivalDate.setValue(LocalDate.now());
        cbWeighbridgeVerified.setSelected(false);
        lblRecordStatus.setText("");
    }

    @FXML
    public void onCheckTodayWasteAction(ActionEvent event) {
        refreshRecords();
        lblRecordStatus.setText("Today's incoming waste updated.");
    }
}