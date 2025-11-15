package com.mobinyousefi.pharmacy.ui;

import javax.swing.*;
import java.awt.*;

/**
 * Project: Pharmacy Management System
 * File: MainFrame.java
 * Author: Mobin Yousefi (GitHub: github.com/mobinyousefi-cs)
 * Description: Main dashboard window with tabs for medicines, doctors, customers, and orders.
 */
public class MainFrame extends JFrame {

    public MainFrame() {
        super("Pharmacy Management - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 600);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Medicines", new MedicinePanel());
        tabbedPane.addTab("Doctors", new DoctorPanel());
        tabbedPane.addTab("Customers", new CustomerPanel());
        tabbedPane.addTab("Orders", new OrderPanel());

        setLayout(new BorderLayout());
        add(createHeader(), BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);
    }

    private JComponent createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        JLabel title = new JLabel("Pharmacy Management System");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 20f));
        header.add(title, BorderLayout.WEST);

        JLabel subtitle = new JLabel("Order medicines, consult doctors, and track orders");
        subtitle.setFont(subtitle.getFont().deriveFont(Font.PLAIN, 12f));
        header.add(subtitle, BorderLayout.SOUTH);
        return header;
    }
}
