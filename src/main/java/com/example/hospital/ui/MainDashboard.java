package com.example.hospital.ui;

import com.example.hospital.dao.PatientDAO;
import com.example.hospital.dao.DoctorDAO;
import com.example.hospital.models.Patient;
import com.example.hospital.models.Doctor;
import com.example.hospital.service.DoctorService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

public class MainDashboard extends JFrame {
    private final PatientDAO patientDAO = new PatientDAO();
    private final DoctorService doctorService = new DoctorService();
    private final DoctorDAO doctorDAO = new DoctorDAO();

    private final DefaultTableModel tableModel = new DefaultTableModel();
    private final JTable table = new JTable(tableModel);
    private final String username;

    public MainDashboard(String username) {
        super("Hospital Management - Dashboard (" + username + ")");
        this.username = username;
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initUI();
        loadPatients();
    }

    // --------------------- UI SETUP ---------------------
    private void initUI() {
        tableModel.setColumnIdentifiers(new String[]{"ID", "Name", "Age", "Gender", "Phone", "Address"});
        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        JPanel controls = new JPanel();

        // Patient Management Buttons
        JButton addBtn = new JButton("Add Patient");
        addBtn.addActionListener((ActionEvent e) -> openPatientForm(null));

        JButton editBtn = new JButton("Edit Patient");
        editBtn.addActionListener((ActionEvent e) -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select patient to edit");
                return;
            }
            int id = (int) tableModel.getValueAt(row, 0);
            openPatientForm(patientDAO.findById(id));
        });

        JButton delBtn = new JButton("Delete Patient");
        delBtn.addActionListener((ActionEvent e) -> {
            int row = table.getSelectedRow();
            if (row == -1) {
                JOptionPane.showMessageDialog(this, "Select patient to delete");
                return;
            }
            int id = (int) tableModel.getValueAt(row, 0);
            int confirm = JOptionPane.showConfirmDialog(this, "Delete patient id " + id + "?", "Confirm", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                if (patientDAO.deletePatient(id)) {
                    loadPatients();
                    JOptionPane.showMessageDialog(this, "Deleted successfully!");
                } else {
                    JOptionPane.showMessageDialog(this, "Delete failed!");
                }
            }
        });

        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener((ActionEvent e) -> loadPatients());

        // 🩺 Doctor Management Button
        JButton doctorBtn = new JButton("Manage Doctors");
        doctorBtn.addActionListener(e -> showDoctorDashboard());

        // Add buttons to control panel
        controls.add(addBtn);
        controls.add(editBtn);
        controls.add(delBtn);
        controls.add(refreshBtn);
        controls.add(doctorBtn);

        add(controls, BorderLayout.SOUTH);
    }

    // --------------------- PATIENT HANDLING ---------------------
    private void openPatientForm(Patient p) {
        PatientFormDialog dialog = new PatientFormDialog(this, p);
        dialog.setVisible(true);
        if (dialog.isSaved()) {
            loadPatients();
        }
    }

    private void loadPatients() {
        tableModel.setRowCount(0);
        List<Patient> list = patientDAO.findAll();
        for (Patient p : list) {
            tableModel.addRow(new Object[]{
                    p.getId(), p.getName(), p.getAge(), p.getGender(), p.getPhone(), p.getAddress()
            });
        }
    }

    // --------------------- DOCTOR HANDLING ---------------------
    private void showDoctorDashboard() {
        List<Doctor> doctors = doctorService.getAllDoctors();

        String[] columns = {"ID", "Name", "Specialization", "Phone", "Email"};
        Object[][] data = new Object[doctors.size()][5];

        for (int i = 0; i < doctors.size(); i++) {
            Doctor d = doctors.get(i);
            data[i][0] = d.getId();
            data[i][1] = d.getName();
            data[i][2] = d.getSpecialization();
            data[i][3] = d.getPhone();
            data[i][4] = d.getEmail();
        }

        JTable doctorTable = new JTable(data, columns);
        JScrollPane scroll = new JScrollPane(doctorTable);

        JButton addDoctorBtn = new JButton("Add Doctor");
        addDoctorBtn.addActionListener(e -> openDoctorForm());

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(scroll, BorderLayout.CENTER);
        panel.add(addDoctorBtn, BorderLayout.SOUTH);

        JFrame doctorFrame = new JFrame("Doctor Management");
        doctorFrame.add(panel);
        doctorFrame.setSize(700, 400);
        doctorFrame.setLocationRelativeTo(this);
        doctorFrame.setVisible(true);
    }

    private void openDoctorForm() {
        DoctorFormDialog dialog = new DoctorFormDialog(this);
        dialog.setVisible(true);

        if (dialog.isSubmitted()) {
            Doctor newDoctor = dialog.getDoctor();
            doctorService.addDoctor(newDoctor);
            JOptionPane.showMessageDialog(this, "Doctor added successfully!");
        }
    }
}
