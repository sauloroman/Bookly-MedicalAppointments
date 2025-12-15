package controllers.doctor;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import bookly.BooklyApp;

import entities.Appointment;
import interfaces.ModalTypeEnum;

import services.AppointmentService;
import services.DoctorSessionService;

import utils.Logout;
import utils.Modal;

import views.DoctorEditInfoView;
import views.DoctorHistoryAppointmentsView;
import views.DoctorMainView;
import views.DoctorQueueView;
import views.DoctorView;

import utils.ShowPanel;
import utils.doctor.DoctorInfo;
import utils.doctor.ActiveDoctorHandler;
import utils.patient.RenderAppointmentTable;
import views.MainFrameView;

public class DoctorController {
    
    private final MainFrameView mainFrameView;
    private final DoctorView doctorView;
    private final DoctorMainView doctorMainView;
    private final DoctorEditInfoView doctorEditInfoView;
    private final DoctorHistoryAppointmentsView doctorHistoryAppointmentsView;
    private final DoctorQueueView doctorQueueView;
    
    private final AppointmentService appointmentService;
    private final DoctorSessionService doctorSessionService;
    
    private final ActiveDoctorHandler activeDoctorHandler;
    private final RenderAppointmentTable renderAppointmentTable;
    private final ShowPanel showPanel;
    private final DoctorInfo doctorInfo;
    private final Logout logout;
    private final Modal modal;
    
    public DoctorController(
        MainFrameView mainFrameView,
        DoctorView doctorView,
        DoctorMainView doctorMainView,
        DoctorEditInfoView doctorEditInfoView,
        DoctorHistoryAppointmentsView doctorHistoryAppointmentsView,
        DoctorQueueView doctorQueueView,
        DoctorSessionService doctorSessionService,
        AppointmentService appointmentService,
        ActiveDoctorHandler activeDoctorHandler,
        RenderAppointmentTable renderAppointmentTable,
        ShowPanel showPanel,
        DoctorInfo doctorInfo,
        Logout logout,
        Modal modal
    ) {
        this.mainFrameView = mainFrameView;
        this.doctorView = doctorView;
        this.doctorMainView = doctorMainView;
        this.doctorEditInfoView = doctorEditInfoView;
        this.doctorHistoryAppointmentsView = doctorHistoryAppointmentsView;
        this.doctorQueueView = doctorQueueView;
        this.activeDoctorHandler = activeDoctorHandler;
        this.doctorSessionService = doctorSessionService;
        this.appointmentService = appointmentService;
        this.renderAppointmentTable = renderAppointmentTable;
        this.showPanel = showPanel;
        this.doctorInfo = doctorInfo;
        this.logout = logout;
        this.modal = modal;
        
        showPanel.doctorSession(doctorMainView);
        initListeners();
        initWindowListener();
    }
    
    private void initListeners() {
        doctorView.historyOption.addActionListener(e -> {
            showPanel.doctorSession(doctorHistoryAppointmentsView);
            renderAppointmentTable.renderHistoryDoctorAppointments(appointmentService.getPastAppointmentsOfDoctor());
            if ( bookly.BooklyApp.doctorSelected == null ) return;
            doctorInfo.loadAppointmentStats();
        });
        
        doctorView.exitMenuItem.addActionListener(e -> handleDoctorLogout());
        
        doctorView.homeOption.addActionListener(e -> showPanel.doctorSession(doctorMainView));
        
        doctorView.queueOption.addActionListener(e -> {
            activeDoctorHandler.loadAppointmentsQueue(doctorQueueView.queuePanel);
            showPanel.doctorSession(doctorQueueView);
        });
        
        doctorView.editDoctorOption.addActionListener(e -> {
            doctorEditInfoView.setVisible(true);
            doctorEditInfoView.setLocation(200, 200);
            doctorInfo.setInEditInfoForm(BooklyApp.doctorSelected);
        });
    }

    private void initWindowListener() {
        doctorView.addWindowListener(new WindowAdapter() {
        @Override
        public void windowClosing(WindowEvent e) {
                handleDoctorLogout();
            }
        });
    }
    
    private void handleDoctorLogout() {
        Appointment attending = activeDoctorHandler.getAttendingAppointment();
        
        if (attending != null) {
            modal.show("No puedes cerrar sesión mientras estás atendiendo una cita.", ModalTypeEnum.warning);
            return;
        }

        if (!logout.logoutDoctor()) return;

        if (!activeDoctorHandler.checkIfQueueIsEmpty()) {
            activeDoctorHandler.cancelAppointments();
        }
        
        doctorSessionService.endActiveSession();
        doctorView.dispose();
        mainFrameView.setVisible(true);
    }

    
}
