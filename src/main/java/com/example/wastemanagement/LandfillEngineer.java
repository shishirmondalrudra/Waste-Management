package com.example.wastemanagement;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class LandfillEngineer {
    private String engineerId;
    private String name;

    public static ArrayList<LandfillZone> landfillZones = new ArrayList<>();
    public static ArrayList<IncomingWasteRecord> incomingWasteRecords = new ArrayList<>();

    public LandfillEngineer() {
    }

    public LandfillEngineer(String engineerId, String name) {
        this.engineerId = engineerId;
        this.name = name;
    }

    public String getEngineerId() {
        return engineerId;
    }

    public void setEngineerId(String engineerId) {
        this.engineerId = engineerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static List<LandfillZone> openCapacityDashboard() {
        if (landfillZones.isEmpty()) {
            landfillZones.add(new LandfillZone("ZONE-A", "Sector North", 5000.0, 3100.0, 1900.0, "Normal"));
            landfillZones.add(new LandfillZone("ZONE-B", "Sector South", 4000.0, 3450.0, 550.0, "Warning"));
            landfillZones.add(new LandfillZone("ZONE-C", "Sector East", 6000.0, 2200.0, 3800.0, "Normal"));
        }
        return landfillZones;
    }

    public static LandfillZone selectLandfillZone(String zoneId) {
        if (zoneId == null) return null;
        for (LandfillZone zone : openCapacityDashboard()) {
            if (zone.getZoneId().equalsIgnoreCase(zoneId) || zone.getZoneName().equalsIgnoreCase(zoneId)) {
                return zone;
            }
        }
        return null;
    }

    public static String checkCapacityStatus(String zoneId) {
        LandfillZone zone = selectLandfillZone(zoneId);
        if (zone == null) return "Unknown";
        double usageRatio = zone.getOccupiedCapacity() / zone.getTotalCapacity();
        String status = usageRatio >= 0.8 ? "Warning" : "Normal";
        zone.setCapacityStatus(status);
        zone.setRemainingCapacity(zone.getTotalCapacity() - zone.getOccupiedCapacity());
        return status;
    }

    public static String viewCapacityReport(String zoneId) {
        LandfillZone zone = selectLandfillZone(zoneId);
        if (zone == null) return "No zone selected.";
        double percentage = (zone.getOccupiedCapacity() / zone.getTotalCapacity()) * 100.0;
        return "Zone ID: " + zone.getZoneId() + "\n" +
                "Zone Name: " + zone.getZoneName() + "\n" +
                "Total Capacity: " + zone.getTotalCapacity() + " Tons\n" +
                "Occupied Capacity: " + zone.getOccupiedCapacity() + " Tons\n" +
                "Remaining Capacity: " + zone.getRemainingCapacity() + " Tons\n" +
                "Occupancy Rate: " + String.format("%.2f", percentage) + "%\n" +
                "Capacity Status: " + zone.getCapacityStatus();
    }

    public static IncomingWasteRecord recordIncomingWaste(String truckId, String wasteType, double wasteQuantity) {
        String recordId = "REC-" + (incomingWasteRecords.size() + 501);
        String arrivalTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
        IncomingWasteRecord record = new IncomingWasteRecord(recordId, truckId, wasteType, wasteQuantity, arrivalTime);
        incomingWasteRecords.add(record);

        if (!landfillZones.isEmpty()) {
            LandfillZone defaultZone = landfillZones.get(0);
            double newOccupied = defaultZone.getOccupiedCapacity() + wasteQuantity;
            defaultZone.setOccupiedCapacity(newOccupied);
            defaultZone.setRemainingCapacity(Math.max(0, defaultZone.getTotalCapacity() - newOccupied));
            checkCapacityStatus(defaultZone.getZoneId());
        }

        return record;
    }

    public static List<IncomingWasteRecord> viewTodaysIncomingWaste() {
        return incomingWasteRecords;
    }

    public static double getTodaysTotalIncomingWaste() {
        double total = 0.0;
        for (IncomingWasteRecord rec : incomingWasteRecords) {
            total += rec.getWasteQuantity();
        }
        return total;
    }

    @Override
    public String toString() {
        return "LandfillEngineer{" +
                "engineerId='" + engineerId + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
