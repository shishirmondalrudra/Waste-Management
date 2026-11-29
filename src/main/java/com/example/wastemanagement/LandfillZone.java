package com.example.wastemanagement;

public class LandfillZone {
    private String zoneId;
    private String zoneName;
    private double totalCapacity;
    private double occupiedCapacity;
    private double remainingCapacity;
    private String capacityStatus;

    public LandfillZone() {
    }

    public LandfillZone(String zoneId, String zoneName, double totalCapacity,
                        double occupiedCapacity, double remainingCapacity, String capacityStatus) {
        this.zoneId = zoneId;
        this.zoneName = zoneName;
        this.totalCapacity = totalCapacity;
        this.occupiedCapacity = occupiedCapacity;
        this.remainingCapacity = remainingCapacity;
        this.capacityStatus = capacityStatus;
    }

    public String getZoneId() {
        return zoneId;
    }

    public void setZoneId(String zoneId) {
        this.zoneId = zoneId;
    }

    public String getZoneName() {
        return zoneName;
    }

    public void setZoneName(String zoneName) {
        this.zoneName = zoneName;
    }

    public double getTotalCapacity() {
        return totalCapacity;
    }

    public void setTotalCapacity(double totalCapacity) {
        this.totalCapacity = totalCapacity;
    }

    public double getOccupiedCapacity() {
        return occupiedCapacity;
    }

    public void setOccupiedCapacity(double occupiedCapacity) {
        this.occupiedCapacity = occupiedCapacity;
    }

    public double getRemainingCapacity() {
        return remainingCapacity;
    }

    public void setRemainingCapacity(double remainingCapacity) {
        this.remainingCapacity = remainingCapacity;
    }

    public String getCapacityStatus() {
        return capacityStatus;
    }

    public void setCapacityStatus(String capacityStatus) {
        this.capacityStatus = capacityStatus;
    }

    @Override
    public String toString() {
        return "LandfillZone{" +
                "zoneId='" + zoneId + '\'' +
                ", zoneName='" + zoneName + '\'' +
                ", totalCapacity=" + totalCapacity +
                ", occupiedCapacity=" + occupiedCapacity +
                ", remainingCapacity=" + remainingCapacity +
                ", capacityStatus='" + capacityStatus + '\'' +
                '}';
    }
}
