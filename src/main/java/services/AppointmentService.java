package services;

import bookly.BooklyApp;
import entities.Appointment;
import java.util.ArrayList;
import models.AppointmentDAO;

public class AppointmentService {
    
    private final AppointmentDAO appointmentDAO;

    public AppointmentService(AppointmentDAO appointmentDAO) {
        this.appointmentDAO = appointmentDAO;
    }
    
    public boolean saveAppointment( Appointment data ) {
        if ( data == null ) return false;
        return appointmentDAO.save(data);
    }
   
    public ArrayList<Appointment> getPastAppointmentsOfUser() {
        return appointmentDAO.getPastAppointmentsOfUser(BooklyApp.patientSelected.getId());
    }
    
    public ArrayList<Appointment> getPastAppointmentsOfDoctor() {
        return appointmentDAO.getPastAppointmetsOfDoctor(BooklyApp.doctorSelected.getId());
    }
    
    public int getNextTurnForDoctor(int doctorId) {
        return appointmentDAO.getNextTurn(doctorId);
    }  
    
    public ArrayList<Appointment> getAppointmentsQueueOfDoctorById( int doctorId ) {
        return appointmentDAO.getQueueAppointmentsByDoctor(doctorId);
    }
    
}
