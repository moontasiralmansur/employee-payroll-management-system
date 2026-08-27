package com.epms;

import java.util.ArrayList;
import java.util.List;

public class EmployeeLinkedList {
    private EmployeeNode head;
    private int size;

    public EmployeeLinkedList() {
        head = null;
        size = 0;
    }

    // Add employee at the end
    public void addEmployee(Employee employee) {
        EmployeeNode newNode = new EmployeeNode(employee);
        if (head == null) {
            head = newNode;
        } else {
            EmployeeNode current = head;
            while (current.getNext() != null) {
                current = current.getNext();
            }
            current.setNext(newNode);
        }
        size++;
    }

    // Remove employee by ID
    public boolean removeEmployee(int id) {
        if (head == null) return false;

        if (head.getEmployee().getId() == id) {
            head = head.getNext();
            size--;
            return true;
        }

        EmployeeNode current = head;
        while (current.getNext() != null) {
            if (current.getNext().getEmployee().getId() == id) {
                current.setNext(current.getNext().getNext());
                size--;
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    // Search employee by ID
    public Employee searchEmployee(int id) {
        EmployeeNode current = head;
        while (current != null) {
            if (current.getEmployee().getId() == id) {
                return current.getEmployee();
            }
            current = current.getNext();
        }
        return null;
    }

    // Search employees by name (partial match)
    public List<Employee> searchEmployeesByName(String name) {
        List<Employee> results = new ArrayList<>();
        EmployeeNode current = head;
        while (current != null) {
            if (current.getEmployee().getName().toLowerCase().contains(name.toLowerCase())) {
                results.add(current.getEmployee());
            }
            current = current.getNext();
        }
        return results;
    }

    // Get all employees sorted by ID (using bubble sort for simplicity)
    public List<Employee> getAllEmployeesSorted() {
        List<Employee> employees = new ArrayList<>();
        EmployeeNode current = head;
        while (current != null) {
            employees.add(current.getEmployee());
            current = current.getNext();
        }

        for (int i = 0; i < employees.size() - 1; i++) {
            for (int j = 0; j < employees.size() - i - 1; j++) {
                if (employees.get(j).getId() > employees.get(j + 1).getId()) {
                    Employee temp = employees.get(j);
                    employees.set(j, employees.get(j + 1));
                    employees.set(j + 1, temp);
                }
            }
        }

        return employees;
    }

    public int getSize() {
        return size;
    }
}