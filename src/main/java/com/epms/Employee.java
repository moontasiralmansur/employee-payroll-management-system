package com.epms;

public class Employee {
    private int id;
    private String name;
    private String jobRole;
    private int salary;

    public Employee(int id, String name, String jobRole, int salary) {
        this.id = id;
        this.name = name;
        this.jobRole = jobRole;
        this.salary = salary;
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getName() { return name; }
    public String getJobRole() { return jobRole; }
    public int getSalary() { return salary; }
    public void setName(String name) { this.name = name; }
    public void setJobRole(String jobRole) { this.jobRole = jobRole; }
    public void setSalary(int salary) { this.salary = salary; }

    @Override
    public String toString() {
        return String.format("ID: %d, Name: %s, Job Role: %s, Salary: %,d", id, name, jobRole, salary);
    }
}