package com.example.wastemanagement.reham_2330814.model;

public class Employee extends User {

    private int employeeId;
    private String department;

    public Employee(int userId, String name,
                    String email, String password,
                    String role, int employeeId,
                    String department) {

        super(userId, name, email, password, role);

        this.employeeId = employeeId;
        this.department = department;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getDepartment() {
        return department;
    }
}