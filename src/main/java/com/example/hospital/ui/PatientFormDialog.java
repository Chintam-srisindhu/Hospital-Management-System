package com.example.hospital.ui;

import com.example.hospital.dao.PatientDAO;
import com.example.hospital.models.Patient;

import javax.swing.*;
import java.awt.*;

public class PatientFormDialog extends JDialog {
    private final JTextField nameField = new JTextField(20);
    private final JTextField ageField = new JTextField(3);
    private final JComboBox<String> genderBox = new JComboBox<>(new String[]{"Male","Female","Other"});
    private final JTextField phoneField = new JTextField(12);
    private final JTextArea addressArea = new JTextArea(3, 20);
    private final JTextArea historyArea = new JTextArea(4, 20);
    private final PatientDAO patientDAO = new PatientDAO();
    private Patient patient;
    private boolean saved = false;

    public PatientFormDialog(Frame owner, Patient patient) {
        super(owner, true);
        this.patient = patient;
        setTitle(patient == null ? "Add Patient" : "Edit Patient");
        setSize(400, 450);
        setLocationRelativeTo(owner);
        initUI();
        if (patient != null) loadPatient();
    }

    private void initUI() {
        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6,6,6,6);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx=0; gbc.gridy=0; p.add(new JLabel("Name:"), gbc);
        gbc.gridx=1; p.add(nameField, gbc);

        gbc.gridx=0; gbc.gridy++; p.add(new JLabel("Age:"), gbc);
        gbc.gridx=1; p.add(ageField, gbc);

        gbc.gridx=0; gbc.gridy++; p.add(new JLabel("Gender:"), gbc);
        gbc.gridx=1; p.add(genderBox, gbc);

        gbc.gridx=0; gbc.gridy++; p.add(new JLabel("Phone:"), gbc);
        gbc.gridx=1; p.add(phoneField, gbc);

        gbc.gridx=0; gbc.gridy++; gbc.anchor = GridBagConstraints.NORTHWEST;
        p.add(new JLabel("Address:"), gbc);
        gbc.gridx=1; p.add(new JScrollPane(addressArea), gbc);

        gbc.gridx=0; gbc.gridy++; p.add(new JLabel("Medical History:"), gbc);
        gbc.gridx=1; p.add(new JScrollPane(historyArea), gbc);

        JButton saveBtn = new JButton("Save");
        saveBtn.addActionListener(e -> onSave());
        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.addActionListener(e -> dispose());

        JPanel btns = new JPanel();
        btns.add(saveBtn); btns.add(cancelBtn);
        gbc.gridx=0; gbc.gridy++; gbc.gridwidth=2;
        p.add(btns, gbc);

        add(p);
    }

    private void loadPatient() {
        nameField.setText(patient.getName());
        ageField.setText(String.valueOf(patient.getAge()));
        genderBox.setSelectedItem(patient.getGender());
        phoneField.setText(patient.getPhone());
        addressArea.setText(patient.getAddress());
        historyArea.setText(patient.getMedicalHistory());
    }

    private void onSave() {
        String name = nameField.getText().trim();
        int age = 0;
        try { age = Integer.parseInt(ageField.getText().trim()); } catch (NumberFormatException ex) { /* ignore, leave 0 */ }
        String gender = (String) genderBox.getSelectedItem();
        String phone = phoneField.getText().trim();
        String address = addressArea.getText().trim();
        String hist = historyArea.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name is required");
            return;
        }

        if (patient == null) {
            Patient p = new Patient();
            p.setName(name); p.setAge(age); p.setGender(gender); p.setPhone(phone); p.setAddress(address); p.setMedicalHistory(hist);
            if (patientDAO.addPatient(p)) {
                saved = true;
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add patient");
            }
        } else {
            patient.setName(name); patient.setAge(age); patient.setGender(gender); patient.setPhone(phone); patient.setAddress(address); patient.setMedicalHistory(hist);
            if (patientDAO.updatePatient(patient)) {
                saved = true;
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update patient");
            }
        }
    }

    public boolean isSaved() { return saved; }
}

