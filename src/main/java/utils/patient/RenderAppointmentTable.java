package utils.patient;

import bookly.BooklyApp;
import javax.swing.table.DefaultTableModel;
import services.DoctorService;
import services.PatientService;
import views.DoctorHistoryAppointmentsView;
import views.PatientHistoryAppointmentsView;
import entities.Appointment;
import java.util.ArrayList;

public class RenderAppointmentTable {
    
    private final DoctorHistoryAppointmentsView doctorHistoryAppointments;
    private final PatientHistoryAppointmentsView patientHistoryAppointments;
    private final DoctorService doctorService;
    private final PatientService patientService;

    public RenderAppointmentTable(
        DoctorHistoryAppointmentsView doctorHistoryAppointments,
        PatientHistoryAppointmentsView patientHistoryAppointments,
        DoctorService doctorService,
        PatientService patientService
    ) {
        this.doctorHistoryAppointments = doctorHistoryAppointments;
        this.patientHistoryAppointments = patientHistoryAppointments;
        this.doctorService = doctorService;
        this.patientService = patientService;
    }
    
    public void renderHistoryAppointments(ArrayList<Appointment> apps) {
        if ( BooklyApp.patientSelected == null ) return;
        
        DefaultTableModel table = PatientAppointmentsTable.create(
            apps,
            doctorService
        );
        patientHistoryAppointments.tableHistoryAppointments.setModel(table);
        patientHistoryAppointments.tableHistoryAppointments.getColumnModel().getColumn(5).setCellRenderer(
            new PatientAppointmentStatusRenderer()
        );
    }
    
    public void renderHistoryDoctorAppointments(ArrayList<Appointment> apps) {
        if (BooklyApp.doctorSelected == null) return;
        
        DefaultTableModel table = PatientAppointmentsTable.createForDoctor(
            apps, 
            patientService
        );
        
        doctorHistoryAppointments.tableHistoryAppointments.setModel(table);
        doctorHistoryAppointments.tableHistoryAppointments.getColumnModel().getColumn(5).setCellRenderer(
            new PatientAppointmentStatusRenderer()
        );
    }
    
}
