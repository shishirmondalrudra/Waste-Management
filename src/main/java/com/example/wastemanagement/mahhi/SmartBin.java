package com.example.wastemanagement.mahhi;

public class SmartBin {
    private String binId;
    private String zone;
    private String location;
    private String status;

    public SmartBin(String binId, String zone, String location, String status) {
        this.binId = binId;
        this.zone = zone;
        this.location = location;
        this.status = status;
    }

    public String getBinId() {
        return binId;
    }

    public String getZone() {
        return zone;
    }

    public String getLocation() {
        return location;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "SmartBin{" +
                "binId='" + binId + '\'' +
                ", zone='" + zone + '\'' +
                ", location='" + location + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
