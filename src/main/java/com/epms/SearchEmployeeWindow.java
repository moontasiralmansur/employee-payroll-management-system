package com.epms;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class SearchEmployeeWindow extends JFrame {
    public SearchEmployeeWindow(EmployeeLinkedList employeeList) {
        setTitle("Search Employee");
        setSize(500, 300);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JLabel searchLabel = new JLabel("Search by ID or Name:");
        JTextField searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");

        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String searchTerm = searchField.getText().trim();
                if (searchTerm.isEmpty()) {
                    resultArea.setText("Please enter search criteria");
                    return;
                }

                try {
                    // Try to search by ID first
                    int id = Integer.parseInt(searchTerm);
                    Employee emp = employeeList.searchEmployee(id);
                    if (emp != null) {
                        resultArea.setText(emp.toString());
                    } else {
                        resultArea.setText("No employee found with ID: " + id);
                    }
                } catch (NumberFormatException ex) {
                    // If not a number, search by name
                    List<Employee> results = employeeList.searchEmployeesByName(searchTerm);
                    if (results.isEmpty()) {
                        resultArea.setText("No employees found with name containing: " + searchTerm);
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Found ").append(results.size()).append(" employee(s):\n\n");
                        for (Employee emp : results) {
                            sb.append(emp.toString()).append("\n\n");
                        }
                        resultArea.setText(sb.toString());
                    }
                }
            }
        });

        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        add(panel);
        setVisible(true);
    }
}