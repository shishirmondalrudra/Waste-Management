package com.example.wastemanagement;

import java.time.LocalDate;

public class CollectionRequest {
    private String requestId;
    private String businessAddress;
    private String wasteType;
    private double wasteQuantity;
    private LocalDate preferredDate;
    private String preferredTime;
    private String scheduledDateTime;
    private String status;
    private Vehicle assignedVehicle;
    private Collector assignedCollector;

    public CollectionRequest() {
    }

    public CollectionRequest(String requestId, String businessAddress, String wasteType, double wasteQuantity,
                             LocalDate preferredDate, String preferredTime, String scheduledDateTime,
                             String status, Vehicle assignedVehicle, Collector assignedCollector) {
        this.requestId = requestId;
        this.businessAddress = businessAddress;
        this.wasteType = wasteType;
        this.wasteQuantity = wasteQuantity;
        this.preferredDate = preferredDate;
        this.preferredTime = preferredTime;
        this.scheduledDateTime = scheduledDateTime;
        this.status = status;
        this.assignedVehicle = assignedVehicle;
        this.assignedCollector = assignedCollector;
    }

    public String getRequestId() {
        return requestId;
    }

    public void setRequestId(String requestId) {
        this.requestId = requestId;
    }

    public String getBusinessAddress() {
        return businessAddress;
    }

    public void setBusinessAddress(String businessAddress) {
        this.businessAddress = businessAddress;
    }

    public String getWasteType() {
        return wasteType;
    }

    public void setWasteType(String wasteType) {
        this.wasteType = wasteType;
    }

    public double getWasteQuantity() {
        return wasteQuantity;
    }

    public void setWasteQuantity(double wasteQuantity) {
        this.wasteQuantity = wasteQuantity;
    }

    public LocalDate getPreferredDate() {
        return preferredDate;
    }

    public void setPreferredDate(LocalDate preferredDate) {
        this.preferredDate = preferredDate;
    }

    public String getPreferredTime() {
        return preferredTime;
    }

    public void setPreferredTime(String preferredTime) {
        this.preferredTime = preferredTime;
    }

    public String getScheduledDateTime() {
        return scheduledDateTime;
    }

    public void setScheduledDateTime(String scheduledDateTime) {
        this.scheduledDateTime = scheduledDateTime;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Vehicle getAssignedVehicle() {
        return assignedVehicle;
    }

    public void setAssignedVehicle(Vehicle assignedVehicle) {
        this.assignedVehicle = assignedVehicle;
    }

    public Collector getAssignedCollector() {
        return assignedCollector;
    }

    public void setAssignedCollector(Collector assignedCollector) {
        this.assignedCollector = assignedCollector;
    }

    @Override
    public String toString() {
        return "CollectionRequest{" +
                "requestId='" + requestId + '\'' +
                ", businessAddress='" + businessAddress + '\'' +
                ", wasteType='" + wasteType + '\'' +
                ", wasteQuantity=" + wasteQuantity +
                ", preferredDate=" + preferredDate +
                ", preferredTime='" + preferredTime + '\'' +
                ", scheduledDateTime='" + scheduledDateTime + '\'' +
                ", status='" + status + '\'' +
                ", assignedVehicle=" + assignedVehicle +
                ", assignedCollector=" + assignedCollector +
                '}';
    }
}
