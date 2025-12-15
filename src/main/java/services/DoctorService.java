package services;

import java.util.ArrayList;
import models.DoctorDAO;
import entities.Doctor;

public class DoctorService {
    
    private final DoctorDAO doctorDAO;

    public DoctorService(DoctorDAO doctorDAO) {
        this.doctorDAO = doctorDAO;
    }

    public ArrayList<Doctor> getAllDoctors() {
        return this.doctorDAO.getAll(1, 1000);
    }
    
    public Doctor getDoctorById( int id ) {
        return this.doctorDAO.getById(id);
    }
    
    public boolean update( int doctorId, Doctor doctor ) {
        return this.doctorDAO.updateDoctor(doctorId, doctor);
    }
    
}

