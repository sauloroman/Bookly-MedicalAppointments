package controllers.doctor;

import entities.Appointment;
import interfaces.ModalTypeEnum;
import javax.swing.Timer;
import utils.Modal;
import utils.appointment.LoadInfoAppointmentTurn;
import utils.doctor.ActiveDoctorHandler;
import views.DoctorQueueView;

public class DoctorQueueController {
    
    private int counter = 5;
    private Timer timer;
    private final DoctorQueueView doctorQueueView;
    private final ActiveDoctorHandler activeDoctorHandler; 
    private final LoadInfoAppointmentTurn loadInfoAppointmentTurn;
    private final Modal modal;

    public DoctorQueueController(
        DoctorQueueView doctorQueueView,
        ActiveDoctorHandler activeDoctorHandler,
        LoadInfoAppointmentTurn loadInfoAppointmentTurn,
        Modal modal
    ) {
        this.doctorQueueView = doctorQueueView;
        this.activeDoctorHandler = activeDoctorHandler;
        this.loadInfoAppointmentTurn = loadInfoAppointmentTurn;
        this.modal = modal;
        
        timerHandler();
        initListeners();
    }
    
    private void timerHandler() {
        counter = 5;
        timer = new Timer(1000, (e) -> {
            doctorQueueView.timerLabel.setText(String.format("00:%02d", counter));
            activeDoctorHandler.loadAppointmentsQueue(doctorQueueView.queuePanel);
            counter--;
            if (counter < 0) {
                counter = 5;
                timer.start();
            }
        });
        timer.start();
    }
    
    private void initListeners() {
        doctorQueueView.btnAttendNextPacient.addActionListener(e -> {
            Appointment next = activeDoctorHandler.attendNextPatient();
            
            if ( next == null ) {
                modal.show("Ya estás atendiendo a un paciente o no hay pacientes en la cola", ModalTypeEnum.warning);
                return;
            }
            
            loadInfoAppointmentTurn.inDoctorQueueView(next);
            activeDoctorHandler.loadAppointmentsQueue(doctorQueueView.queuePanel);
        });

        doctorQueueView.btnFinishAppointment.addActionListener(e -> {
            Appointment attendingAppointment = activeDoctorHandler.getAttendingAppointment();
            if ( attendingAppointment == null ) {
                modal.show("No estás atendiendo ninguna cita", ModalTypeEnum.error);
                return;
            }
            
            if ( modal.confirm("¿Está seguro de finalizar la cita?") == 1) return;
            activeDoctorHandler.finishCurrentPatient();
            activeDoctorHandler.loadAppointmentsQueue(doctorQueueView.queuePanel);
            loadInfoAppointmentTurn.inDoctorQueueView(null);
        });
        
        doctorQueueView.btnCancelAppointments.addActionListener(e -> {
            if ( activeDoctorHandler.checkIfQueueIsEmpty() ) {
                modal.show("No hay citas por cancelar", ModalTypeEnum.warning);
                return;
            }
            
            Appointment attendingAppointment = activeDoctorHandler.getAttendingAppointment();
            if ( attendingAppointment != null ) {
                modal.show("Termina de atender la cita actual", ModalTypeEnum.error);
                return;
            }
            
            if ( modal.confirm("¿Está seguro de cancelar las citas?") == 1) return;
            
            activeDoctorHandler.cancelAppointments();
            activeDoctorHandler.loadAppointmentsQueue(doctorQueueView.queuePanel);
            loadInfoAppointmentTurn.inDoctorQueueView(null);
        });
    }
    
}
