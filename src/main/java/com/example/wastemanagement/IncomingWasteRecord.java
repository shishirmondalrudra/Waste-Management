package com.example.wastemanagement;

public class IncomingWasteRecord {
    private String recordId;
    private String truckId;
    private String wasteType;
    private double wasteQuantity;
    private String arrivalTime;

    public IncomingWasteRecord() {
    }

    public IncomingWasteRecord(String recordId, String truckId, String wasteType,
                               double wasteQuantity, String arrivalTime) {
        this.recordId = recordId;
        this.truckId = truckId;
        this.wasteType = wasteType;
        this.wasteQuantity = wasteQuantity;
        this.arrivalTime = arrivalTime;
    }

    public String getRecordId() {
        return recordId;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    public String getTruckId() {
        return truckId;
    }

    public void setTruckId(String truckId) {
        this.truckId = truckId;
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

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    @Override
    public String toString() {
        return "IncomingWasteRecord{" +
                "recordId='" + recordId + '\'' +
                ", truckId='" + truckId + '\'' +
                ", wasteType='" + wasteType + '\'' +
                ", wasteQuantity=" + wasteQuantity +
                ", arrivalTime='" + arrivalTime + '\'' +
                '}';
    }
}
