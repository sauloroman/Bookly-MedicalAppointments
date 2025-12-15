package utils.doctor;

import bookly.BooklyApp;
import entities.Appointment;
import entities.Doctor;
import interfaces.AppointmentStatus;
import java.util.ArrayList;
import java.util.Queue;
import javax.swing.JLabel;
import javax.swing.JPanel;
import services.AppointmentQueueService;
import services.DoctorService;
import services.DoctorSessionService;
import services.PatientService;
import views.DoctorMainView;

public class ActiveDoctorHandler {

    private final DoctorMainView doctorMainView;
    private final DoctorSessionService doctorSessionService;
    private final DoctorService doctorService;
    private final AppointmentQueueService appointmentQueueService;
    private final LoadQueueDoctor loadQueueDoctor;

    public ActiveDoctorHandler(
        DoctorMainView doctorMainView,
        DoctorSessionService doctorSessionService,
        DoctorService doctorService,
        AppointmentQueueService appointmentQueueService,
        PatientService patientService
    ) {
        this.doctorMainView = doctorMainView;
        this.doctorSessionService = doctorSessionService;
        this.doctorService = doctorService;
        this.appointmentQueueService = appointmentQueueService;
        this.loadQueueDoctor = new LoadQueueDoctor(patientService);
    }

    public Doctor getActiveDoctor() {
        int id = doctorSessionService.getActiveDoctorId();
        return doctorService.getDoctorById(id);
    }

    public void logoutDoctor() {
        appointmentQueueService.clearQueue();
        BooklyApp.doctorSelected = null;
    }
    
    public int getActiveDoctorId() {
        return doctorSessionService.getActiveDoctorId();
    }

    public Queue<Appointment> getQueueDoctor() {
        return appointmentQueueService.getQueue();
    }

    public void loadGeneralInfo(JLabel fieldName, JLabel fieldSpecialty) {
        Doctor d = getActiveDoctor();

        if (d == null) {
            fieldName.setText("Doctor activo: No disponible");
            fieldSpecialty.setText("Especialidad: No disponible");
            return;
        }

        fieldName.setText("Doctor activo: " + d.getName());
        fieldSpecialty.setText("Especialidad: " + d.getSpecialty());
    }
    
    public void updateInfoInMainView( Doctor doctor ) {
        doctorMainView.doctorName.setText(doctor.getName());
        doctorMainView.doctorSpecialty.setText(doctor.getSpecialty());
        doctorMainView.doctorPhone.setText(doctor.getPhone());
        doctorMainView.doctorEmail.setText(doctor.getEmail());
        doctorMainView.doctorStatus.setText(doctor.getActivo() ? "Activo" : "Inactivo");
        doctorMainView.doctorId.setText(doctor.getId() + "");
    }
    
    public void refreshQueue() {        
        int doctorId = getActiveDoctorId();
        appointmentQueueService.refreshFromDatabase(doctorId);
    }

    public void loadAppointmentsQueue(JPanel panel) {
        refreshQueue();
        loadQueueDoctor.load(appointmentQueueService.getQueue(), panel);
    }
    
    public boolean userAlreadyInQueue() {
        return getQueueDoctor()
            .stream()
            .anyMatch(a -> a.getIdPatient() == BooklyApp.patientSelected.getId());
    }
    
    public Appointment getAppointmentInQueue() {
        return getQueueDoctor()
            .stream()
            .filter(a -> a.getIdPatient() == BooklyApp.patientSelected.getId())
            .findFirst()
            .orElse(null);
    }
    
    public Appointment getAttendingAppointment() {
        return getQueueDoctor()
            .stream()
            .filter(a -> a.getStatus() == AppointmentStatus.atendiendo)
            .findFirst()
            .orElse(null);
    }
    
    public Appointment finishCurrentPatient() {
        return appointmentQueueService.finishCurrent();
    }
    
    public Appointment attendNextPatient() {
        int doctorId = getActiveDoctorId();
        return appointmentQueueService.attendNext(doctorId);
    }
    
    public boolean cancelAppointments() {
        int doctorId = getActiveDoctorId();
        return appointmentQueueService.cancelAppointmentsInQueue(doctorId);
    }
    
    public boolean checkIfQueueIsEmpty() {
        return appointmentQueueService.isEmpty();
    }
    
    public boolean cancelAppointment( int appointmentId ) {
        return appointmentQueueService.cancelAppointment(appointmentId);
    }
    
}




