package utils.patient;

import entities.Appointment;
import entities.Patient;
import interfaces.AppointmentStatus;
import java.util.ArrayList;
import java.util.stream.Collectors;
import services.AppointmentService;
import views.PatientEditInfoView;
import views.PatientHistoryAppointmentsView;
import views.PatientMainView;

public class PatientInfo {
    
    private final PatientMainView patientMainView;
    private final PatientEditInfoView patientEditInfoView;
    private final PatientHistoryAppointmentsView patientHistoryAppointmentsView;
    
    private final AppointmentService appointmentService; 

    public PatientInfo(
        PatientMainView patientMainView,
        PatientEditInfoView patientEditInfoView,
        PatientHistoryAppointmentsView patientHistoryAppointmentsView,
        AppointmentService appointmentService
    ) {
        this.patientMainView = patientMainView;
        this.patientEditInfoView = patientEditInfoView;
        this.patientHistoryAppointmentsView = patientHistoryAppointmentsView;
        this.appointmentService = appointmentService;
    }
    
    public void setInMainView (Patient patient) {
        patientMainView.patientName.setText(patient.getName());
        patientMainView.patientPhone.setText(patient.getPhone());
        patientMainView.patientStatus.setText(patient.getActivo() ? "Activo" : "Inactivo");
        patientMainView.patientRegisterDate.setText(patient.getRegisterDate().toString());
        patientMainView.patientId.setText(patient.getId() + "");
    }
    
    public void setInEditInfoForm(Patient patient) {
        patientEditInfoView.editPatientName.setText(patient.getName());
        patientEditInfoView.editPatientPhone.setText(patient.getPhone());
    }
    
    public void setStats() {
        ArrayList<Appointment> historialAppointments = appointmentService.getPastAppointmentsOfUser();
        patientHistoryAppointmentsView.quantityTotal.setText(historialAppointments.size() + "");

        ArrayList<Appointment> historialAttendedAppointments = historialAppointments.stream()
                .filter(a -> a.getStatus() == AppointmentStatus.atendida)
                .collect(Collectors.toCollection(ArrayList::new));
        patientHistoryAppointmentsView.quantityAttended.setText(historialAttendedAppointments.size() + "");

        ArrayList<Appointment> historialCancelledAppointments = historialAppointments.stream()
                .filter(a -> a.getStatus() == AppointmentStatus.cancelada)
                .collect(Collectors.toCollection(ArrayList::new));
        patientHistoryAppointmentsView.quantityCanceled.setText(historialCancelledAppointments.size() + "");
    }
    
}
