package com.example.wastemanagement.reham_2330814.model;

public class RecyclingCenterManager extends Employee {

    private String centerName;

    public RecyclingCenterManager(
            int userId,
            String name,
            String email,
            String password,
            int employeeId,
            String department,
            String centerName) {

        super(userId, name, email, password,
                "Recycling Center Manager",
                employeeId, department);

        this.centerName = centerName;
    }

    public String getCenterName() {
        return centerName;
    }

    public void monitorRecycling() {
        System.out.println("Monitoring recycling operations...");
    }

    public void assignEmployeeTask() {
        System.out.println("Assigning tasks to recycling employees...");
    }

    public void generateOperationalReport() {
        System.out.println("Generating recycling operational report...");
    }
}