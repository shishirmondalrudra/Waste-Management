package com.example.wastemanagement.mahhi;

import java.time.LocalDate;

public class MaintenanceRecord {
    private String maintenanceRecordId;
    private String binId;
    private String maintenanceType;
    private String faultDescription;
    private LocalDate maintenanceDate;

    public MaintenanceRecord(String maintenanceRecordId, String binId, String maintenanceType, String faultDescription, LocalDate maintenanceDate) {
        this.maintenanceRecordId = maintenanceRecordId;
        this.binId = binId;
        this.maintenanceType = maintenanceType;
        this.faultDescription = faultDescription;
        this.maintenanceDate = maintenanceDate;
    }

    public String getMaintenanceRecordId() {
        return maintenanceRecordId;
    }

    public String getBinId() {
        return binId;
    }

    public String getMaintenanceType() {
        return maintenanceType;
    }

    public String getFaultDescription() {
        return faultDescription;
    }

    public LocalDate getMaintenanceDate() {
        return maintenanceDate;
    }

    @Override
    public String toString() {
        return "MaintenanceRecord{" +
                "maintenanceRecordId='" + maintenanceRecordId + '\'' +
                ", binId='" + binId + '\'' +
                ", maintenanceType='" + maintenanceType + '\'' +
                ", faultDescription='" + faultDescription + '\'' +
                ", maintenanceDate=" + maintenanceDate +
                '}';
    }

}
