package com.example.wastemanagement;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BusinessOwner {
    private String ownerId;
    private String name;

    public static ArrayList<CollectionRequest> collectionRequests = new ArrayList<>();

    public BusinessOwner() {
    }

    public BusinessOwner(String ownerId, String name) {
        this.ownerId = ownerId;
        this.name = name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static CollectionRequest requestWasteCollection(String businessAddress, String wasteType,
                                                            double wasteQuantity, LocalDate preferredDate,
                                                            String preferredTime) {
        String requestId = "REQ-" + (collectionRequests.size() + 101);
        String scheduledDateTime = preferredDate != null ? preferredDate + " " + preferredTime : "Pending Schedule";
        Vehicle vehicle = new Vehicle("VEH-" + (collectionRequests.size() + 1), "TRK-" + (1000 + collectionRequests.size() * 11));
        Collector collector = new Collector("COL-" + (collectionRequests.size() + 1), "Collector " + (char)('A' + (collectionRequests.size() % 26)));
        CollectionRequest req = new CollectionRequest(requestId, businessAddress, wasteType, wasteQuantity,
                preferredDate, preferredTime, scheduledDateTime, "Pending", vehicle, collector);
        collectionRequests.add(req);
        return req;
    }

    public static List<CollectionRequest> viewMyCollectionRequests() {
        return collectionRequests;
    }

    public static CollectionRequest trackCollection(String requestId) {
        if (requestId == null) return null;
        for (CollectionRequest req : collectionRequests) {
            if (requestId.equalsIgnoreCase(req.getRequestId())) {
                return req;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "BusinessOwner{" +
                "ownerId='" + ownerId + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
