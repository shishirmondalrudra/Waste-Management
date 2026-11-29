package com.example.wastemanagement;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.List;

public class businesstrackController {

    @FXML
    private ComboBox<String> cbStatusFilter;

    @FXML
    private DatePicker dpFilterDate;

    @FXML
    private CheckBox cbActiveOnly;

    @FXML
    private Button btnLoadRequests;

    @FXML
    private TableView<CollectionRequest> tvRequests;

    @FXML
    private TableColumn<CollectionRequest, String> colReqId;

    @FXML
    private TableColumn<CollectionRequest, String> colAddr;

    @FXML
    private TableColumn<CollectionRequest, String> colWaste;

    @FXML
    private TableColumn<CollectionRequest, Double> colQty;

    @FXML
    private TableColumn<CollectionRequest, String> colDate;

    @FXML
    private TableColumn<CollectionRequest, String> colStatus;

    @FXML
    private ComboBox<String> cbRequestId;

    @FXML
    private Button btnTrackCollection;

    @FXML
    private TextField tfCurrentStatus;

    @FXML
    private TextArea taCollectionDetails;

    private ObservableList<CollectionRequest> displayedList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        cbStatusFilter.setItems(FXCollections.observableArrayList(
                "All", "Pending", "Assigned", "On The Way", "Completed"
        ));
        cbStatusFilter.setValue("All");

        colReqId.setCellValueFactory(new PropertyValueFactory<>("requestId"));
        colAddr.setCellValueFactory(new PropertyValueFactory<>("businessAddress"));
        colWaste.setCellValueFactory(new PropertyValueFactory<>("wasteType"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("wasteQuantity"));
        colDate.setCellValueFactory(cellData -> {
            LocalDate d = cellData.getValue().getPreferredDate();
            return new SimpleStringProperty(d != null ? d.toString() : "N/A");
        });
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        refreshRequestsList();
    }

    private void refreshRequestsList() {
        displayedList.clear();
        List<CollectionRequest> all = BusinessOwner.viewMyCollectionRequests();
        String filter = cbStatusFilter.getValue();
        LocalDate filterDate = dpFilterDate.getValue();
        boolean activeOnly = cbActiveOnly.isSelected();

        ObservableList<String> ids = FXCollections.observableArrayList();

        for (CollectionRequest req : all) {
            ids.add(req.getRequestId());
            boolean matchStatus = filter == null || "All".equalsIgnoreCase(filter) || req.getStatus().equalsIgnoreCase(filter);
            boolean matchDate = filterDate == null || (req.getPreferredDate() != null && req.getPreferredDate().equals(filterDate));
            boolean matchActive = !activeOnly || !"Completed".equalsIgnoreCase(req.getStatus());

            if (matchStatus && matchDate && matchActive) {
                displayedList.add(req);
            }
        }
        tvRequests.setItems(displayedList);
        cbRequestId.setItems(ids);

        if (!ids.isEmpty() && cbRequestId.getValue() == null) {
            cbRequestId.setValue(ids.get(0));
        }
    }

    @FXML
    public void onLoadRequestsAction(ActionEvent event) {
        refreshRequestsList();
    }

    @FXML
    public void onTrackCollectionAction(ActionEvent event) {
        String reqId = cbRequestId.getValue();
        if (reqId == null || reqId.trim().isEmpty()) {
            taCollectionDetails.setText("Please select a Request ID from the dropdown.");
            tfCurrentStatus.setText("");
            return;
        }

        CollectionRequest found = BusinessOwner.trackCollection(reqId.trim());
        if (found != null) {
            tfCurrentStatus.setText(found.getStatus());
            String vehicleInfo = found.getAssignedVehicle() != null ?
                    found.getAssignedVehicle().getVehicleNumber() + " (ID: " + found.getAssignedVehicle().getVehicleId() + ")" : "Unassigned";
            String collectorInfo = found.getAssignedCollector() != null ?
                    found.getAssignedCollector().getName() + " (ID: " + found.getAssignedCollector().getCollectorId() + ")" : "Unassigned";

            String details = "TRACKING DETAILS FOR " + found.getRequestId() + "\n" +
                    "Status: " + found.getStatus() + "\n" +
                    "Location: " + found.getBusinessAddress() + "\n" +
                    "Waste Type: " + found.getWasteType() + " | Quantity: " + found.getWasteQuantity() + " Tons\n" +
                    "Scheduled Slot: " + found.getScheduledDateTime() + "\n" +
                    "Assigned Vehicle: " + vehicleInfo + "\n" +
                    "Assigned Collector: " + collectorInfo;
            taCollectionDetails.setText(details);
        } else {
            tfCurrentStatus.setText("Not Found");
            taCollectionDetails.setText("No collection request found with ID: " + reqId);
        }
    }
}