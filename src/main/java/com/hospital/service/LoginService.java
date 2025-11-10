package com.hospital.service;

import com.hospital.DAO.DoctorDAO;
import com.hospital.DO.Doctor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Service
public class LoginService {
    @Autowired
    private DoctorDAO doctorDAO;

    public Doctor getDoctorByID(String id) {
        System.out.println(id);
        Doctor doctor = doctorDAO.getDoctorById(id);
        if (doctor != null) {
            System.out.println(doctor.getD_Name());
        }

        return doctor;
    }
}
