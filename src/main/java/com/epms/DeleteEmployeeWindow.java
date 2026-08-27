package com.epms;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class DeleteEmployeeWindow extends JFrame {
    public DeleteEmployeeWindow(EmployeeLinkedList employeeList, JSONFileHandler jsonFileHandler) {
        setTitle("Delete Employee");
        setSize(500, 250);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));


        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JLabel searchLabel = new JLabel("Enter Employee ID:");
        JTextField searchField = new JTextField(15);
        JButton searchButton = new JButton("Search");
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);


        JTextArea resultArea = new JTextArea(5, 30);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(resultArea);


        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        JButton confirmButton = new JButton("Confirm Delete");
        confirmButton.setEnabled(false);
        JButton cancelButton = new JButton("Cancel");
        buttonPanel.add(confirmButton);
        buttonPanel.add(cancelButton);

        mainPanel.add(searchPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);


        searchButton.addActionListener(e -> {
            try {
                int id = Integer.parseInt(searchField.getText().trim());
                Employee emp = employeeList.searchEmployee(id);
                if (emp != null) {
                    resultArea.setText(emp.toString());
                    confirmButton.setEnabled(true);
                } else {
                    resultArea.setText("No employee found with ID: " + id);
                    confirmButton.setEnabled(false);
                }
            } catch (NumberFormatException ex) {
                resultArea.setText("Please enter a valid employee ID");
                confirmButton.setEnabled(false);
            }
        });


        confirmButton.addActionListener(e -> {
            int id = Integer.parseInt(searchField.getText().trim());
            int response = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to delete this employee?", "Confirm Delete",
                    JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

            if (response == JOptionPane.YES_OPTION) {
                if (employeeList.removeEmployee(id)) {
                    jsonFileHandler.saveEmployees(employeeList.getAllEmployeesSorted());
                    JOptionPane.showMessageDialog(this,
                            "Employee deleted successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Failed to delete employee", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        cancelButton.addActionListener(e -> dispose());

        add(mainPanel);
        setVisible(true);
    }
}