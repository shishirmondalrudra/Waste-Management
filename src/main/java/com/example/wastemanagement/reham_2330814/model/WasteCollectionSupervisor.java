package com.example.wastemanagement.reham_2330814.model;

public class WasteCollectionSupervisor extends Employee {

    private String assignedArea;

    public WasteCollectionSupervisor(
            int userId,
            String name,
            String email,
            String password,
            int employeeId,
            String department,
            String assignedArea) {

        super(userId, name, email, password,
                "Waste Collection Supervisor",
                employeeId, department);

        this.assignedArea = assignedArea;
    }

    public String getAssignedArea() {
        return assignedArea;
    }

    public void monitorCollection() {
        System.out.println("Monitoring waste collection activities...");
    }

    public void assignCollectionRoute() {
        System.out.println("Assigning collection routes to teams...");
    }

    public void generateCollectionReport() {
        System.out.println("Generating collection performance report...");
    }
}