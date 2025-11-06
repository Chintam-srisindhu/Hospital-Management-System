package com.example.hospital.service;

import com.example.hospital.dao.DoctorDAO;
import com.example.hospital.models.Doctor;

import java.util.List;

public class DoctorService {
    private final DoctorDAO doctorDAO = new DoctorDAO();

    public boolean addDoctor(Doctor d) {
        return doctorDAO.addDoctor(d);
    }

    public boolean updateDoctor(Doctor d) {
        return doctorDAO.updateDoctor(d);
    }

    public boolean deleteDoctor(int id) {
        return doctorDAO.deleteDoctor(id);
    }

    public List<Doctor> getAllDoctors() {
        return doctorDAO.getAllDoctors();
    }
}

