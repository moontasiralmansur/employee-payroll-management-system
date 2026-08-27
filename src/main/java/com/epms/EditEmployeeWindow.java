package com.epms;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class EditEmployeeWindow extends JFrame {
    public EditEmployeeWindow(EmployeeLinkedList employeeList, JSONFileHandler jsonFileHandler) {
        setTitle("Edit Employee");
        setSize(450, 350);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));


        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JLabel searchLabel = new JLabel("Search by ID:");
        JTextField searchField = new JTextField(15);
        JButton searchButton = new JButton("Search");
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);


        JPanel detailsPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        detailsPanel.setBorder(BorderFactory.createTitledBorder("Employee Details"));

        JLabel idLabel = new JLabel("Employee ID:");
        JTextField idField = new JTextField();
        idField.setEditable(false);

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JLabel jobRoleLabel = new JLabel("Job Role:");
        JTextField jobRoleField = new JTextField();

        JLabel salaryLabel = new JLabel("Salary:");
        JTextField salaryField = new JTextField();

        detailsPanel.add(idLabel);
        detailsPanel.add(idField);
        detailsPanel.add(nameLabel);
        detailsPanel.add(nameField);
        detailsPanel.add(jobRoleLabel);
        detailsPanel.add(jobRoleField);
        detailsPanel.add(salaryLabel);
        detailsPanel.add(salaryField);


        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton updateButton = new JButton("Update Employee");
        updateButton.setEnabled(false);
        JButton cancelButton = new JButton("Cancel");
        buttonPanel.add(updateButton);
        buttonPanel.add(cancelButton);

        mainPanel.add(searchPanel, BorderLayout.NORTH);
        mainPanel.add(detailsPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);


        searchButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(searchField.getText().trim());
                Employee emp = employeeList.searchEmployee(id);
                if (emp != null) {
                    idField.setText(String.valueOf(emp.getId()));
                    nameField.setText(emp.getName());
                    jobRoleField.setText(emp.getJobRole());
                    salaryField.setText(String.valueOf(emp.getSalary()));
                    updateButton.setEnabled(true);
                } else {
                    JOptionPane.showMessageDialog(this,
                            "No employee found with ID: " + id, "Not Found", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a valid employee ID", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });


        updateButton.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                String jobRole = jobRoleField.getText().trim();
                int salary = Integer.parseInt(salaryField.getText().replace(",", ""));

                if (name.isEmpty() || jobRole.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                            "Name and Job Role cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int id = Integer.parseInt(idField.getText());
                Employee emp = employeeList.searchEmployee(id);
                if (emp != null) {
                    emp.setName(name);
                    emp.setJobRole(jobRole);
                    emp.setSalary(salary);
                    jsonFileHandler.saveEmployees(employeeList.getAllEmployeesSorted());
                    JOptionPane.showMessageDialog(this,
                            "Employee updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a valid salary", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelButton.addActionListener(e -> dispose());

        add(mainPanel);
        setVisible(true);
    }
}