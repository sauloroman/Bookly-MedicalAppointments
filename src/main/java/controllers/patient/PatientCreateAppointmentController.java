package controllers.patient;

import java.time.LocalDate;
import java.time.LocalTime;
import bookly.BooklyApp;
import entities.Patient;
import entities.Appointment;
import entities.Doctor;
import interfaces.ModalTypeEnum;
import interfaces.AppointmentStatus;
import services.AppointmentQueueService;
import services.AppointmentService;
import utils.Modal;
import utils.ShowPanel;
import utils.appointment.LoadInfoAppointmentTurn;
import utils.doctor.ActiveDoctorHandler;
import views.PatientCreateAppointmentView;
import views.PatientQueueView;

public class PatientCreateAppointmentController {
    
    private final PatientCreateAppointmentView createAppointment;
    private final PatientQueueView patientQueueView;
    private final AppointmentService appointmentService;
    private final AppointmentQueueService appointmentQueueService;
    private final ActiveDoctorHandler activeDoctorHandler;
    private final LoadInfoAppointmentTurn loadInfoAppointmentTurn;
    private final ShowPanel showPanel;
    private final Modal modal;

    public PatientCreateAppointmentController(
        PatientCreateAppointmentView createAppointment,
        PatientQueueView patientQueueView,
        AppointmentService appointmentService,
        AppointmentQueueService appointmentQueueService,
        ActiveDoctorHandler activeDoctorHandler,
        LoadInfoAppointmentTurn loadInfoAppointmentTurn,
        ShowPanel showPanel,
        Modal modal
    ) {
        this.createAppointment = createAppointment;
        this.patientQueueView = patientQueueView;
        this.appointmentService = appointmentService;
        this.appointmentQueueService = appointmentQueueService;
        this.activeDoctorHandler = activeDoctorHandler;
        this.loadInfoAppointmentTurn = loadInfoAppointmentTurn;
        this.showPanel = showPanel;
        this.modal = modal;
        
        initListeners();
    }
    
    private void initListeners() {
        createAppointment.btnRegisterAppointment.addActionListener(e -> registerAppointment());
    }
    
    private void registerAppointment() {
        String reason = createAppointment.reasonAppointment.getText();
        
        Patient patient = BooklyApp.patientSelected;
        int patientId = patient != null ? patient.getId() : -1;
        
        if ( patientId == -1 ) {
            modal.show("No se pudo identificar el paciente", ModalTypeEnum.error);
            return;
        }
        
        Doctor doctor = activeDoctorHandler.getActiveDoctor();        
        
        if ( !isFormDataValid(reason) ) return;
        
        LocalDate date = LocalDate.now();
        LocalTime time = LocalTime.now().withNano(0);
        int nextTurn = appointmentService.getNextTurnForDoctor(doctor.getId());
        
        Appointment appointment = new Appointment(
                patientId,
                doctor.getId(),
                date.toString(),
                time.toString(),
                nextTurn,
                reason,
                AppointmentStatus.en_cola
        );
        
        if ( !appointmentService.saveAppointment(appointment) ) {
            modal.show("No se pudo registrar el turno. Intenta nuevamente", ModalTypeEnum.error);
            return;
        }
        
        appointmentQueueService.addNewAppointment(appointment);
        
        modal.show("Tu turno fue registrado correctamente.\nNúmero de turno: " + nextTurn, ModalTypeEnum.success);
        loadInfoAppointmentTurn.inPatientQueueView(appointment);
        activeDoctorHandler.loadGeneralInfo( patientQueueView.appointmentDoctorName, patientQueueView.appointmentDoctorSpecialty );
        activeDoctorHandler.loadAppointmentsQueue(patientQueueView.queuePanel);
        showPanel.patientSession(patientQueueView);
        patientQueueView.selectDoctorTitle.setText(BooklyApp.patientSelected.getName());
        clearForm();
    }
    
    private boolean isFormDataValid(String reason) {        
        if ( reason == null || reason.trim().isEmpty() ) {
            modal.show("El motivo de la cita es obligatorio", ModalTypeEnum.error);
            return false;
        } 
        return true;
    }
    
    private void clearForm() {
        createAppointment.reasonAppointment.setText("");
    }
    
}
