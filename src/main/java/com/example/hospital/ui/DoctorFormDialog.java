package com.example.hospital.ui;

import com.example.hospital.models.Doctor;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class DoctorFormDialog extends JDialog {
    private JTextField nameField, specializationField, phoneField, emailField;
    private boolean submitted = false;
    private Doctor doctor;

    public DoctorFormDialog(Frame owner) {
        super(owner, "Add Doctor", true);
        setupForm();
    }

    private void setupForm() {
        setLayout(new GridLayout(5, 2, 10, 10));

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Specialization:"));
        specializationField = new JTextField();
        add(specializationField);

        add(new JLabel("Phone:"));
        phoneField = new JTextField();
        add(phoneField);

        add(new JLabel("Email:"));
        emailField = new JTextField();
        add(emailField);

        JButton saveBtn = new JButton("Save");
        saveBtn.addActionListener(this::onSave);
        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(e -> dispose());

        add(saveBtn);
        add(cancelBtn);

        pack();
        setLocationRelativeTo(null);
    }

    private void onSave(ActionEvent e) {
        doctor = new Doctor(
                nameField.getText(),
                specializationField.getText(),
                phoneField.getText(),
                emailField.getText()
        );
        submitted = true;
        dispose();
    }

    public boolean isSubmitted() { return submitted; }
    public Doctor getDoctor() { return doctor; }
}

