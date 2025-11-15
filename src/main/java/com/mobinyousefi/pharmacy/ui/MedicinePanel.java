package com.mobinyousefi.pharmacy.ui;

import com.mobinyousefi.pharmacy.dao.MedicineDao;
import com.mobinyousefi.pharmacy.model.Medicine;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

/**
 * Project: Pharmacy Management System
 * File: MedicinePanel.java
 * Author: Mobin Yousefi (GitHub: github.com/mobinyousefi-cs)
 * Description: Swing panel for viewing and editing medicines.
 */
public class MedicinePanel extends JPanel {

    private final MedicineDao medicineDao = new MedicineDao();
    private final DefaultTableModel tableModel;
    private final JTable table;

    private final JTextField nameField = new JTextField();
    private final JTextField manufacturerField = new JTextField();
    private final JTextField priceField = new JTextField();
    private final JTextField stockField = new JTextField();

    public MedicinePanel() {
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        tableModel = new DefaultTableModel(new Object[]{"ID", "Name", "Manufacturer", "Unit Price", "Stock"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(createFormPanel(), BorderLayout.EAST);

        reloadData();
    }

    private JComponent createFormPanel() {
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setPreferredSize(new Dimension(320, 0));

        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);
        formPanel.add(Box.createVerticalStrut(8));

        formPanel.add(new JLabel("Manufacturer:"));
        formPanel.add(manufacturerField);
        formPanel.add(Box.createVerticalStrut(8));

        formPanel.add(new JLabel("Unit Price (USD):"));
        formPanel.add(priceField);
        formPanel.add(Box.createVerticalStrut(8));

        formPanel.add(new JLabel("Stock Quantity:"));
        formPanel.add(stockField);
        formPanel.add(Box.createVerticalStrut(12));

        JButton addButton = new JButton("Add");
        addButton.addActionListener(e -> handleAdd());

        JButton updateButton = new JButton("Update Selected");
        updateButton.addActionListener(e -> handleUpdate());

        JButton deleteButton = new JButton("Delete Selected");
        deleteButton.addActionListener(e -> handleDelete());

        formPanel.add(addButton);
        formPanel.add(Box.createVerticalStrut(4));
        formPanel.add(updateButton);
        formPanel.add(Box.createVerticalStrut(4));
        formPanel.add(deleteButton);

        return formPanel;
    }

    private void reloadData() {
        tableModel.setRowCount(0);
        try {
            List<Medicine> medicines = medicineDao.findAll();
            for (Medicine m : medicines) {
                tableModel.addRow(new Object[]{
                        m.getId(),
                        m.getName(),
                        m.getManufacturer(),
                        m.getUnitPrice(),
                        m.getStockQuantity()
                });
            }
        } catch (SQLException e) {
            showError("Failed to load medicines: " + e.getMessage());
        }
    }

    private void handleAdd() {
        try {
            Medicine m = new Medicine();
            m.setName(nameField.getText().trim());
            m.setManufacturer(manufacturerField.getText().trim());
            m.setUnitPrice(new BigDecimal(priceField.getText().trim()));
            m.setStockQuantity(Integer.parseInt(stockField.getText().trim()));

            medicineDao.insert(m);
            reloadData();
            clearForm();
        } catch (Exception ex) {
            showError("Failed to add medicine: " + ex.getMessage());
        }
    }

    private void handleUpdate() {
        int row = table.getSelectedRow();
        if (row < 0) {
            showError("Select a row to update.");
            return;
        }

        Long id = (Long) tableModel.getValueAt(row, 0);

        try {
            Medicine m = new Medicine();
            m.setId(id);
            m.setName(nameField.getText().trim());
            m.setManufacturer(manufacturerField.getText().trim());
            m.setUnitPrice(new BigDecimal(priceField.getText().trim()));
            m.setStockQuantity(Integer.parseInt(stockField.getText().trim()));

            medicineDao.update(m);
            reloadData();
            clearForm();
        } catch (Exception ex) {
            showError("Failed to update medicine: " + ex.getMessage());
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
                "Are you sure you want to delete this medicine?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            medicineDao.delete(id);
            reloadData();
        } catch (Exception ex) {
            showError("Failed to delete medicine: " + ex.getMessage());
        }
    }

    private void clearForm() {
        nameField.setText("");
        manufacturerField.setText("");
        priceField.setText("");
        stockField.setText("");
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
