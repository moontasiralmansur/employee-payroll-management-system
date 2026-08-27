package com.epms;

public class EmployeeNode {
    private Employee employee;
    private EmployeeNode next;

    public EmployeeNode(Employee employee) {
        this.employee = employee;
        this.next = null;
    }

    // Getters and Setters
    public Employee getEmployee() { return employee; }
    public EmployeeNode getNext() { return next; }
    public void setNext(EmployeeNode next) { this.next = next; }
}