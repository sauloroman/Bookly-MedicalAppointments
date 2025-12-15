package utils;

import bookly.BooklyApp;
import services.AppointmentQueueService;

public class Logout {
   
    private final AppointmentQueueService appointmentQueueService;
    private final Modal modal;

    public Logout(
        AppointmentQueueService appointmentQueueService,
        Modal modal
    ) {
        this.appointmentQueueService = appointmentQueueService;
        this.modal = modal;
    }
        
    public boolean logoutDoctor() {
        if ( modal.confirm("¿Desea cerrar sesión?") == 1 ) return false;
        appointmentQueueService.clearQueue();
        BooklyApp.doctorSelected = null;
        return true;
    }
    
    public boolean logoutPatient() {
        if ( modal.confirm("¿Desea cerrar sesión?") == 1 ) return false;
        BooklyApp.patientSelected = null;
        return true;
    }
    
}
