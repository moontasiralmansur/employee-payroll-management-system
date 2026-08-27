package com.epms;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DisplayAllEmployeesWindow extends JFrame {
    public DisplayAllEmployeesWindow(EmployeeLinkedList employeeList) {
        setTitle("All Employees");
        setSize(600, 400);
        setLocationRelativeTo(null);

        String[] columnNames = {"ID", "Name", "Job Role", "Salary"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);


        List<Employee> employees = employeeList.getAllEmployeesSorted();


        for (Employee emp : employees) {
            Object[] rowData = {
                    emp.getId(),
                    emp.getName(),
                    emp.getJobRole(),
                    String.format("%,d", emp.getSalary())
            };
            model.addRow(rowData);
        }


        JTable table = new JTable(model);
        table.setFillsViewportHeight(true);
        JScrollPane scrollPane = new JScrollPane(table);


        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> {
            model.setRowCount(0);
            List<Employee> updatedEmployees = employeeList.getAllEmployeesSorted();
            for (Employee emp : updatedEmployees) {
                Object[] rowData = {
                        emp.getId(),
                        emp.getName(),
                        emp.getJobRole(),
                        String.format("%,d", emp.getSalary())
                };
                model.addRow(rowData);
            }
        });

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(refreshButton);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }
}