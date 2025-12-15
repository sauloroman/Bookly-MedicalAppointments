package utils.doctor;

import bookly.BooklyApp;
import entities.Appointment;
import entities.Doctor;
import interfaces.AppointmentStatus;
import java.util.ArrayList;
import java.util.stream.Collectors;
import services.AppointmentService;
import views.DoctorEditInfoView;
import views.DoctorHistoryAppointmentsView;
import views.DoctorMainView;

public class DoctorInfo {
 
    private final DoctorMainView doctorMainView;
    private final DoctorEditInfoView doctorEditInfoView;
    private final DoctorHistoryAppointmentsView doctorHistoryAppointmentsView;
    private final AppointmentService appointmentService; 
    
    public DoctorInfo(
        DoctorMainView doctorMainView,
        DoctorEditInfoView doctorEditInfoView,
        DoctorHistoryAppointmentsView doctorHistoryAppointmentsView,
        AppointmentService appointmentService
    ) {
        this.doctorMainView = doctorMainView;
        this.doctorEditInfoView = doctorEditInfoView;
        this.doctorHistoryAppointmentsView = doctorHistoryAppointmentsView;
        this.appointmentService = appointmentService;
    }
    
    public void setInMainView( Doctor doctor ) {
        doctorMainView.doctorId.setText(String.valueOf(doctor.getId()));
        doctorMainView.doctorName.setText(doctor.getName());
        doctorMainView.doctorSpecialty.setText(doctor.getSpecialty());
        doctorMainView.doctorPhone.setText(doctor.getPhone());
        doctorMainView.doctorEmail.setText(doctor.getEmail());
        doctorMainView.doctorStatus.setText(doctor.getActivo() ? "Activo" : "Inactivo");
    }
    
    public void setInEditInfoForm( Doctor doctor ) {
        doctorEditInfoView.editDoctorName.setText(doctor.getName());
        doctorEditInfoView.editDoctorEmail.setText(doctor.getEmail());
        doctorEditInfoView.editDoctorPhone.setText(doctor.getPhone());
        doctorEditInfoView.editDoctorSpecialty.setText(doctor.getSpecialty());
    }
    
    public void loadAppointmentStats() {
        ArrayList<Appointment> historialAppointments = appointmentService.getPastAppointmentsOfDoctor();
        doctorHistoryAppointmentsView.quantityTotal.setText(historialAppointments.size() + "");

        ArrayList<Appointment> historialAttendedAppointments = historialAppointments.stream()
                .filter(a -> a.getStatus() == AppointmentStatus.atendida)
                .collect(Collectors.toCollection(ArrayList::new));
        doctorHistoryAppointmentsView.quantityAttended.setText(historialAttendedAppointments.size() + "");

        ArrayList<Appointment> historialCancelledAppointments = historialAppointments.stream()
                .filter(a -> a.getStatus() == AppointmentStatus.cancelada)
                .collect(Collectors.toCollection(ArrayList::new));
        doctorHistoryAppointmentsView.quantityCanceled.setText(historialCancelledAppointments.size() + "");
    }
    
}
