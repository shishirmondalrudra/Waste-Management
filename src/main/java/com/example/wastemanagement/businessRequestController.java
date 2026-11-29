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

public class businessRequestController {

    @FXML
    private TextField tfBusinessAddress;

    @FXML
    private ComboBox<String> cbWasteType;

    @FXML
    private TextField tfWasteQuantity;

    @FXML
    private DatePicker dpPreferredDate;

    @FXML
    private ComboBox<String> cbPreferredTime;

    @FXML
    private CheckBox cbUrgentPickup;

    @FXML
    private CheckBox cbConfirmTerms;

    @FXML
    private Button btnSubmitRequest;

    @FXML
    private Button btnClearForm;

    @FXML
    private Label lblStatusMessage;

    @FXML
    private TextArea taConfirmation;

    @FXML
    private TableView<CollectionRequest> tvRecentRequests;

    @FXML
    private TableColumn<CollectionRequest, String> colRequestId;

    @FXML
    private TableColumn<CollectionRequest, String> colAddress;

    @FXML
    private TableColumn<CollectionRequest, String> colWasteType;

    @FXML
    private TableColumn<CollectionRequest, Double> colQuantity;

    @FXML
    private TableColumn<CollectionRequest, String> colStatus;

    @FXML
    private Button btnRefreshRequests;

    private ObservableList<CollectionRequest> requestList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        cbWasteType.setItems(FXCollections.observableArrayList(
                "Organic Waste", "Recyclable Plastic", "Hazardous Chemical", "Electronic Waste", "General Solid Waste"
        ));
        cbPreferredTime.setItems(FXCollections.observableArrayList(
                "09:00 AM - 11:00 AM", "11:00 AM - 01:00 PM", "02:00 PM - 04:00 PM", "04:00 PM - 06:00 PM"
        ));

        colRequestId.setCellValueFactory(new PropertyValueFactory<>("requestId"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("businessAddress"));
        colWasteType.setCellValueFactory(new PropertyValueFactory<>("wasteType"));
        colQuantity.setCellValueFactory(new PropertyValueFactory<>("wasteQuantity"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        loadRequestsTable();
    }

    private void loadRequestsTable() {
        requestList.clear();
        requestList.addAll(BusinessOwner.viewMyCollectionRequests());
        tvRecentRequests.setItems(requestList);
    }

    @FXML
    public void onSubmitRequestAction(ActionEvent event) {
        String address = tfBusinessAddress.getText();
        String wasteType = cbWasteType.getValue();
        String quantityStr = tfWasteQuantity.getText();
        LocalDate date = dpPreferredDate.getValue();
        String time = cbPreferredTime.getValue();

        if (address == null || address.trim().isEmpty() ||
                wasteType == null || quantityStr == null || quantityStr.trim().isEmpty() ||
                date == null || time == null) {
            lblStatusMessage.setText("Error: Please fill in all fields.");
            return;
        }

        double quantity;
        try {
            quantity = Double.parseDouble(quantityStr.trim());
            if (quantity <= 0) {
                lblStatusMessage.setText("Error: Quantity must be greater than zero.");
                return;
            }
        } catch (NumberFormatException e) {
            lblStatusMessage.setText("Error: Invalid quantity format.");
            return;
        }

        CollectionRequest newRequest = BusinessOwner.requestWasteCollection(address.trim(), wasteType, quantity, date, time);

        String confirmationMsg = "REQUEST CONFIRMED\n" +
                "Request ID: " + newRequest.getRequestId() + "\n" +
                "Address: " + newRequest.getBusinessAddress() + "\n" +
                "Waste: " + newRequest.getWasteType() + " (" + newRequest.getWasteQuantity() + " Tons)\n" +
                "Scheduled Date & Time: " + newRequest.getScheduledDateTime() + "\n" +
                "Status: " + newRequest.getStatus() + "\n" +
                "Assigned Vehicle: " + newRequest.getAssignedVehicle().getVehicleNumber() + "\n" +
                "Assigned Collector: " + newRequest.getAssignedCollector().getName() + "\n" +
                "Urgent Pickup: " + (cbUrgentPickup.isSelected() ? "Yes" : "No");

        taConfirmation.setText(confirmationMsg);
        lblStatusMessage.setText("Request submitted successfully!");
        loadRequestsTable();
    }

    @FXML
    public void onClearFormAction(ActionEvent event) {
        tfBusinessAddress.clear();
        cbWasteType.getSelectionModel().clearSelection();
        tfWasteQuantity.clear();
        dpPreferredDate.setValue(null);
        cbPreferredTime.getSelectionModel().clearSelection();
        cbUrgentPickup.setSelected(false);
        cbConfirmTerms.setSelected(false);
        lblStatusMessage.setText("");
    }

    @FXML
    public void onRefreshRequestsAction(ActionEvent event) {
        loadRequestsTable();
        lblStatusMessage.setText("Table refreshed.");
    }
}