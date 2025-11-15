package com.mobinyousefi.pharmacy.ui;

import com.mobinyousefi.pharmacy.dao.CustomerDao;
import com.mobinyousefi.pharmacy.dao.MedicineDao;
import com.mobinyousefi.pharmacy.dao.OrderDao;
import com.mobinyousefi.pharmacy.model.Customer;
import com.mobinyousefi.pharmacy.model.Medicine;
import com.mobinyousefi.pharmacy.model.Order;
import com.mobinyousefi.pharmacy.model.OrderStatus;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Project: Pharmacy Management System
 * File: OrderPanel.java
 * Author: Mobin Yousefi (GitHub: github.com/mobinyousefi-cs)
 * Description: Swing panel to place and track medicine orders.
 */
public class OrderPanel extends JPanel {

    private final OrderDao orderDao = new OrderDao();
    private final CustomerDao customerDao = new CustomerDao();
    private final MedicineDao medicineDao = new MedicineDao();

    private final DefaultTableModel tableModel;
    private final JTable table;

    private final JComboBox<Customer> customerCombo = new JComboBox<>();
    private final JComboBox<Medicine> medicineCombo = new JComboBox<>();
    private final JSpinner quantitySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 1000, 1));

    public OrderPanel() {
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));

        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Customer", "Medicine", "Qty", "Total", "Status", "Created"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(createFormPanel(), BorderLayout.EAST);

        reloadCombos();
        reloadData();
    }

    private JComponent createFormPanel() {
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setPreferredSize(new Dimension(360, 0));

        formPanel.add(new JLabel("Customer:"));
        formPanel.add(customerCombo);
        formPanel.add(Box.createVerticalStrut(8));

        formPanel.add(new JLabel("Medicine:"));
        formPanel.add(medicineCombo);
        formPanel.add(Box.createVerticalStrut(8));

        formPanel.add(new JLabel("Quantity:"));
        formPanel.add(quantitySpinner);
        formPanel.add(Box.createVerticalStrut(12));

        JButton placeOrderButton = new JButton("Place Order");
        placeOrderButton.addActionListener(e -> handlePlaceOrder());

        JButton markDispensedButton = new JButton("Mark as Dispensed");
        markDispensedButton.addActionListener(e -> handleMarkDispensed());

        formPanel.add(placeOrderButton);
        formPanel.add(Box.createVerticalStrut(4));
        formPanel.add(markDispensedButton);

        return formPanel;
    }

    private void reloadCombos() {
        customerCombo.removeAllItems();
        medicineCombo.removeAllItems();
        try {
            List<Customer> customers = customerDao.findAll();
            for (Customer c : customers) {
                customerCombo.addItem(c);
            }
            List<Medicine> medicines = medicineDao.findAll();
            for (Medicine m : medicines) {
                medicineCombo.addItem(m);
            }
        } catch (SQLException e) {
            showError("Failed to load customers/medicines: " + e.getMessage());
        }
    }

    private void reloadData() {
        tableModel.setRowCount(0);
        try {
            List<Order> orders = orderDao.findAll();
            for (Order o : orders) {
                tableModel.addRow(new Object[]{
                        o.getId(),
                        o.getCustomerId(),
                        o.getMedicineId(),
                        o.getQuantity(),
                        o.getTotalPrice(),
                        o.getStatus(),
                        o.getCreatedAt()
                });
            }
        } catch (SQLException e) {
            showError("Failed to load orders: " + e.getMessage());
        }
    }

    private void handlePlaceOrder() {
        Customer customer = (Customer) customerCombo.getSelectedItem();
        Medicine medicine = (Medicine) medicineCombo.getSelectedItem();
        if (customer == null || medicine == null) {
            showError("Select a customer and a medicine.");
            return;
        }

        int quantity = (int) quantitySpinner.getValue();
        if (quantity <= 0) {
            showError("Quantity must be positive.");
            return;
        }

        try {
            BigDecimal total = medicine.getUnitPrice().multiply(BigDecimal.valueOf(quantity));
            Order order = new Order();
            order.setCustomerId(customer.getId());
            order.setMedicineId(medicine.getId());
            order.setQuantity(quantity);
            order.setTotalPrice(total);
            order.setStatus(OrderStatus.PENDING);
            order.setCreatedAt(LocalDateTime.now());

            orderDao.insert(order);

            // Adjust stock
            int newStock = medicine.getStockQuantity() - quantity;
            medicineDao.updateStock(medicine.getId(), newStock);
            medicine.setStockQuantity(newStock);

            reloadData();
        } catch (Exception ex) {
            showError("Failed to place order: " + ex.getMessage());
        }
    }

    private void handleMarkDispensed() {
        int row = table.getSelectedRow();
        if (row < 0) {
            showError("Select an order to mark as dispensed.");
            return;
        }
        Long id = (Long) tableModel.getValueAt(row, 0);
        try {
            orderDao.updateStatus(id, OrderStatus.DISPENSED);
            reloadData();
        } catch (Exception ex) {
            showError("Failed to update order status: " + ex.getMessage());
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
