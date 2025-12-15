package services;

import java.util.Queue;
import models.AppointmentDAO;
import entities.Appointment;
import interfaces.AppointmentStatus;
import java.util.ArrayList;
import java.util.LinkedList;

public class AppointmentQueueService {

    private final AppointmentDAO appointmentDAO;
    private final Queue<Appointment> queue;

    public AppointmentQueueService(AppointmentDAO appointmentDAO) {
        this.appointmentDAO = appointmentDAO;
        this.queue = new LinkedList<>();
    }

    public void initializeQueue(int doctorId) {
        ArrayList<Appointment> appointments = appointmentDAO.getQueueAppointmentsByDoctor(doctorId);
        queue.clear();
        queue.addAll(appointments);
    }

    public Queue<Appointment> getQueue() {
        return queue;
    }
    
    public boolean isEmpty() {
        return queue.isEmpty();
    }
    
    public void clearQueue() {
        queue.clear();
    }

    public void addNewAppointment(Appointment appointment) {
        queue.offer(appointment);
    }

    public void refreshFromDatabase(int doctorId) {
        initializeQueue(doctorId);
    }
    
    public boolean cancelAppointmentsInQueue( int doctorId ) {        
        for( Appointment app: queue ) {
            try {
                appointmentDAO.updateAppointmentStatus(app.getId(), AppointmentStatus.cancelada);
            } catch(Exception e) {
                System.out.println("Error al cancelar las citas: " + e.getMessage());
                return false;
            }
        }
        
        return true;
    }
    
    public boolean cancelAppointment( int appointmentId ) {
        return appointmentDAO.updateAppointmentStatus(appointmentId, AppointmentStatus.cancelada);
    }
    
    public Appointment attendNext(int doctorId) {
        refreshFromDatabase(doctorId);
        
        Appointment alreadyAttending = queue.stream()
                .filter(a -> a.getStatus() == AppointmentStatus.atendiendo)
                .findFirst()
                .orElse(null);
        if ( alreadyAttending != null ) return null;
        
        Appointment next = queue.peek();
        if ( next == null ) return null;
        
        next.setStatus(AppointmentStatus.atendiendo);
        appointmentDAO.updateAppointmentStatus(next.getId(), AppointmentStatus.atendiendo);
        
        return next;
    }

    public Appointment finishCurrent() {
        Appointment current = queue.poll();
        
        if ( current != null ) {
            appointmentDAO.updateAppointmentStatus(current.getId(), AppointmentStatus.atendida);
        }
        
        return current;
    } 
   
}
