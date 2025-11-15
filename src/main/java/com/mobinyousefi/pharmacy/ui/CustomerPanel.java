package com.mobinyousefi.pharmacy.ui;

import com.mobinyousefi.pharmacy.dao.CustomerDao;
import com.mobinyousefi.pharmacy.model.Customer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

/**
 * Project: Pharmacy Management System
 * File: CustomerPanel.java
 * Author: Mobin Yousefi (GitHub: github.com/mobinyousefi-cs)
 * Description: Swing panel for managing pharmacy customers.
 */
public class CustomerPanel extends JPanel {

    private final CustomerDao customerDao = new CustomerDao();
    private final DefaultTableModel tableModel;
    private final JTable table;

    private final JTextField nameField = new JTextField();
    private final JTextField emailField = new JTextField();
    private final JTextField phoneField = new JTextField();

    public CustomerPanel() {
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        tableModel = new DefaultTableModel(new Object[]{"ID", "Name", "Email", "Phone"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(createFormPanel(), BorderLayout.EAST);

        reloadData();
    }

    private JComponent createFormPanel() {
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setPreferredSize(new Dimension(320, 0));

        formPanel.add(new JLabel("Full Name:"));
        formPanel.add(nameField);
        formPanel.add(Box.createVerticalStrut(8));

        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);
        formPanel.add(Box.createVerticalStrut(8));

        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);
        formPanel.add(Box.createVerticalStrut(12));

        JButton addButton = new JButton("Add");
        addButton.addActionListener(e -> handleAdd());

        JButton deleteButton = new JButton("Delete Selected");
        deleteButton.addActionListener(e -> handleDelete());

        formPanel.add(addButton);
        formPanel.add(Box.createVerticalStrut(4));
        formPanel.add(deleteButton);

        return formPanel;
    }

    private void reloadData() {
        tableModel.setRowCount(0);
        try {
            List<Customer> customers = customerDao.findAll();
            for (Customer c : customers) {
                tableModel.addRow(new Object[]{
                        c.getId(), c.getFullName(), c.getEmail(), c.getPhone()
                });
            }
        } catch (SQLException e) {
            showError("Failed to load customers: " + e.getMessage());
        }
    }

    private void handleAdd() {
        try {
            Customer c = new Customer();
            c.setFullName(nameField.getText().trim());
            c.setEmail(emailField.getText().trim());
            c.setPhone(phoneField.getText().trim());
            customerDao.insert(c);
            reloadData();
            clearForm();
        } catch (Exception ex) {
            showError("Failed to add customer: " + ex.getMessage());
        }
    }

    private void handleDelete() {
        int row = table.getSelectedRow();
        if (row < 0) {
            showError("Select a row to delete.");
            return;
        }
        Long id = (Long) tableModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this customer?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            customerDao.delete(id);
            reloadData();
        } catch (Exception ex) {
            showError("Failed to delete customer: " + ex.getMessage());
        }
    }

    private void clearForm() {
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
