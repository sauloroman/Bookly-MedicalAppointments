package controllers.patient;

import entities.Appointment;
import interfaces.ModalTypeEnum;
import javax.swing.Timer;
import utils.Modal;
import utils.appointment.LoadInfoAppointmentTurn;
import utils.doctor.ActiveDoctorHandler;
import views.PatientQueueView;

public class PatientQueueController {
    
    private int counter = 5;
    private Timer timer;
    private final PatientQueueView patientQueueView;
    private final ActiveDoctorHandler activeDoctorHandler; 
    private final LoadInfoAppointmentTurn loadInfoAppointmentTurn;
    private final Modal modal;
    
    public PatientQueueController(
        PatientQueueView patientQueueView,
        ActiveDoctorHandler activeDoctorHandler,
        LoadInfoAppointmentTurn loadInfoAppointmentTurn,
        Modal modal
    ) {
        this.patientQueueView = patientQueueView;
        this.activeDoctorHandler = activeDoctorHandler;
        this.loadInfoAppointmentTurn = loadInfoAppointmentTurn;
        this.modal = modal;
        
        timerHandler();
        initListeners();
    }
    
    private void timerHandler() {
        counter = 5;
        timer = new Timer(1000, (e) -> {
            patientQueueView.timerLabel.setText(String.format("00:%02d", counter));
            if ( bookly.BooklyApp.patientSelected != null ) {
                checkIfAttendingAppointment();
            }
            counter--;
            if (counter < 0) {
                counter = 5;
                timer.start();
            }
        });
        timer.start();
    }
    
    private void initListeners() {
       patientQueueView.btnCancelAppointment.addActionListener(e -> {
            Appointment userAppointment = activeDoctorHandler.getAppointmentInQueue();

            if ( userAppointment == null ) {
                modal.show("No tienes citas por cancelar", ModalTypeEnum.warning);
                return;
            }
            
            Appointment appointmentAttending = activeDoctorHandler.getAttendingAppointment();           
            
            if ( appointmentAttending != null && userAppointment.getId() == appointmentAttending.getId() ) {
               modal.show("No puedes cancelar una cita activa", ModalTypeEnum.warning);
            } else {
               if ( modal.confirm("¿Está seguro de cancelar la cita?") == 1) return;
               activeDoctorHandler.cancelAppointment(userAppointment.getId());
               loadInfoAppointmentTurn.inPatientQueueView(activeDoctorHandler.getAppointmentInQueue());
            }
           
       });
    }
    
    private void checkIfAttendingAppointment() {
        activeDoctorHandler.loadAppointmentsQueue(patientQueueView.queuePanel);
            Appointment appointment = activeDoctorHandler.getAttendingAppointment();

            if (appointment != null &&
                appointment.getIdPatient() == bookly.BooklyApp.patientSelected.getId()) {
                loadInfoAppointmentTurn.inPatientQueueAttendingAppointmentView(appointment);
            } else {
                loadInfoAppointmentTurn.inPatientQueueView(
                    activeDoctorHandler.getAppointmentInQueue()
                );
            }
    }
    
    
}
