package com.mobinyousefi.pharmacy;

import com.mobinyousefi.pharmacy.ui.LoginFrame;

import javax.swing.*;

/**
 * Project: Pharmacy Management System
 * File: App.java
 * Author: Mobin Yousefi (GitHub: github.com/mobinyousefi-cs)
 * Description: Application entry point.
 */
public final class App {

    private App() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
            }
            new LoginFrame().setVisible(true);
        });
    }
}
