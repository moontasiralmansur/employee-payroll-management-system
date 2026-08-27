package com.epms;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class AddEmployeeWindow extends JFrame {
    private int newId;

    public AddEmployeeWindow(EmployeeLinkedList employeeList, JSONFileHandler jsonFileHandler) {
        setTitle("Add New Employee");
        setSize(400, 300);
        setLocationRelativeTo(null);

        // Generate unique random ID
        Random random = new Random();
        boolean uniqueIdFound = false;
        while (!uniqueIdFound) {
            int potentialId = 10000 + random.nextInt(90000);
            if (employeeList.searchEmployee(potentialId) == null) {
                this.newId = potentialId;
                uniqueIdFound = true;
            }
        }

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel idLabel = new JLabel("Employee ID:");
        JTextField idField = new JTextField(String.valueOf(this.newId));
        idField.setEditable(false);

        JLabel nameLabel = new JLabel("Name:");
        JTextField nameField = new JTextField();

        JLabel jobRoleLabel = new JLabel("Job Role:");
        JTextField jobRoleField = new JTextField();

        JLabel salaryLabel = new JLabel("Salary:");
        JTextField salaryField = new JTextField();

        JButton confirmButton = new JButton("Confirm Employee");
        JButton dismissButton = new JButton("Dismiss");

        panel.add(idLabel);
        panel.add(idField);
        panel.add(nameLabel);
        panel.add(nameField);
        panel.add(jobRoleLabel);
        panel.add(jobRoleField);
        panel.add(salaryLabel);
        panel.add(salaryField);
        panel.add(confirmButton);
        panel.add(dismissButton);

        confirmButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String name = nameField.getText().trim();
                    String jobRole = jobRoleField.getText().trim();
                    String salaryText = salaryField.getText().replace(",", "");
                    int salary = Integer.parseInt(salaryText);

                    if (name.isEmpty() || jobRole.isEmpty()) {
                        JOptionPane.showMessageDialog(AddEmployeeWindow.this,
                                "Name and Job Role cannot be empty", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    Employee newEmployee = new Employee(newId, name, jobRole, salary);
                    employeeList.addEmployee(newEmployee);
                    jsonFileHandler.saveEmployees(employeeList.getAllEmployeesSorted());

                    JOptionPane.showMessageDialog(AddEmployeeWindow.this,
                            "Employee added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(AddEmployeeWindow.this,
                            "Please enter a valid salary", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        dismissButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });

        add(panel);
        setVisible(true);
    }
}