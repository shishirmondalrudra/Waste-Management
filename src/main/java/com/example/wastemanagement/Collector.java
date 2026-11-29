package com.example.wastemanagement;

public class Collector {
    private String collectorId;
    private String name;

    public Collector() {
    }

    public Collector(String collectorId, String name) {
        this.collectorId = collectorId;
        this.name = name;
    }

    public String getCollectorId() {
        return collectorId;
    }

    public void setCollectorId(String collectorId) {
        this.collectorId = collectorId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Collector{" +
                "collectorId='" + collectorId + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
