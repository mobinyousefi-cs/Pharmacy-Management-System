package com.mobinyousefi.pharmacy.ui;

import com.mobinyousefi.pharmacy.dao.DoctorDao;
import com.mobinyousefi.pharmacy.model.Doctor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

/**
 * Project: Pharmacy Management System
 * File: DoctorPanel.java
 * Author: Mobin Yousefi (GitHub: github.com/mobinyousefi-cs)
 * Description: Swing panel for listing doctors available for consultation.
 */
public class DoctorPanel extends JPanel {

    private final DoctorDao doctorDao = new DoctorDao();
    private final DefaultTableModel tableModel;
    private final JTable table;

    private final JTextField nameField = new JTextField();
    private final JTextField specializationField = new JTextField();
    private final JTextField contactField = new JTextField();

    public DoctorPanel() {
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        tableModel = new DefaultTableModel(new Object[]{"ID", "Name", "Specialization", "Contact"}, 0) {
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

        formPanel.add(new JLabel("Specialization:"));
        formPanel.add(specializationField);
        formPanel.add(Box.createVerticalStrut(8));

        formPanel.add(new JLabel("Contact Number:"));
        formPanel.add(contactField);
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
            List<Doctor> doctors = doctorDao.findAll();
            for (Doctor d : doctors) {
                tableModel.addRow(new Object[]{
                        d.getId(), d.getFullName(), d.getSpecialization(), d.getContactNumber()
                });
            }
        } catch (SQLException e) {
            showError("Failed to load doctors: " + e.getMessage());
        }
    }

    private void handleAdd() {
        try {
            Doctor d = new Doctor();
            d.setFullName(nameField.getText().trim());
            d.setSpecialization(specializationField.getText().trim());
            d.setContactNumber(contactField.getText().trim());
            doctorDao.insert(d);
            reloadData();
            clearForm();
        } catch (Exception ex) {
            showError("Failed to add doctor: " + ex.getMessage());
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
                "Are you sure you want to delete this doctor?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            doctorDao.delete(id);
            reloadData();
        } catch (Exception ex) {
            showError("Failed to delete doctor: " + ex.getMessage());
        }
    }

    private void clearForm() {
        nameField.setText("");
        specializationField.setText("");
        contactField.setText("");
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
