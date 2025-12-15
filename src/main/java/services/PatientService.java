package services;

import java.util.ArrayList;
import models.PatientDAO;
import entities.Patient;

public class PatientService {
    
    private final PatientDAO patientDAO;

    public PatientService(PatientDAO patientDAO) {
        this.patientDAO = patientDAO;
    }
    
    public boolean savePatient(Patient data) {
        if ( data == null ) return false;
        return patientDAO.save(data);
    }
    
    public Patient getById( int patientId ) {
        if ( patientId < 0 ) return null;
        return this.patientDAO.getById(patientId);
    }
    
    public ArrayList<Patient> getAllPatients() {
        return this.patientDAO.getAll(1, 1000);
    }
    
    public boolean updatePatient( int patientId, Patient patient ) {
        return patientDAO.updatePatient(patientId, patient);
    }
    
}
