package com.example.hospital;

import com.example.hospital.ui.LoginFrame;

import javax.swing.*;

public class App {
    public static void main(String[] args) {
        // set look and feel to system
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });
    }
}

