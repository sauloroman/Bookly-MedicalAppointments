package controllers.patient;

import java.awt.event.WindowEvent;
import java.awt.event.WindowAdapter;
import bookly.BooklyApp;
import entities.Appointment;
import entities.Doctor;
import interfaces.ModalTypeEnum;
import services.AppointmentService;
import utils.Logout;
import utils.Modal;
import utils.ShowPanel;
import utils.appointment.LoadInfoAppointmentTurn;
import utils.doctor.ActiveDoctorHandler;
import utils.patient.PatientInfo;
import utils.patient.RenderAppointmentTable;
import views.MainFrameView;
import views.PatientCreateAppointmentView;
import views.PatientHistoryAppointmentsView;
import views.PatientMainView;
import views.PatientQueueView;
import views.PatientView;
import views.PatientEditInfoView;

public class PatientController {
    
    private final MainFrameView mainFrameView;
    private final PatientView patientView;
    private final PatientMainView patientMainView;
    private final PatientQueueView patientQueueView;
    private final PatientCreateAppointmentView createAppointmentView;
    private final PatientEditInfoView patientEditInfoView;
    private final PatientHistoryAppointmentsView patientHistoryAppointmentsView;
    private final AppointmentService appointmentService;
    private final LoadInfoAppointmentTurn loadInfoAppointmentTurn;
    private final RenderAppointmentTable renderAppointmentTable;
    private final ActiveDoctorHandler activeDoctorHandler;
    private final PatientInfo patientInfo;
    private final ShowPanel showPanel;
    private final Modal modal;
    private final Logout logout;

    public PatientController(
        MainFrameView mainFrameView,
        PatientView patientView,
        PatientMainView patientMainView,
        PatientQueueView patientQueueView,
        PatientCreateAppointmentView createAppointmentView,
        PatientEditInfoView patientEditInfoView,
        PatientHistoryAppointmentsView patientHistoryAppointmentsView,
        AppointmentService appointmentService,
        RenderAppointmentTable renderAppointmentTable,
        ActiveDoctorHandler activeDoctorHandler,
        LoadInfoAppointmentTurn loadInfoAppointmentTurn,
        PatientInfo patientInfo,
        ShowPanel showPanel,
        Logout logout,
        Modal modal
    ) {
        this.mainFrameView = mainFrameView;
        this.patientView = patientView;
        this.patientMainView = patientMainView;
        this.patientQueueView = patientQueueView;
        this.createAppointmentView = createAppointmentView;
        this.patientEditInfoView = patientEditInfoView;
        this.patientHistoryAppointmentsView = patientHistoryAppointmentsView;
        this.appointmentService = appointmentService;
        this.renderAppointmentTable = renderAppointmentTable;
        this.activeDoctorHandler = activeDoctorHandler;
        this.loadInfoAppointmentTurn = loadInfoAppointmentTurn;
        this.patientInfo = patientInfo;
        this.showPanel = showPanel;
        this.logout = logout;
        this.modal = modal;

        showPanel.patientSession(patientMainView);
        initWindowListener();
        initListeners();
    }

    private void initListeners() {
        patientView.createAppointmentOption.addActionListener(e -> tryOpenCreateAppointment());
        
        patientView.homeOption.addActionListener(e -> showPanel.patientSession(patientMainView));

        patientView.historyOption.addActionListener(e -> {
            showPanel.patientSession(patientHistoryAppointmentsView);
            renderAppointmentTable.renderHistoryAppointments(appointmentService.getPastAppointmentsOfUser());
            if ( BooklyApp.patientSelected == null ) return;
            patientInfo.setStats();
        });
        
        patientView.editUserOption.addActionListener( e -> {
            patientEditInfoView.setVisible(true);
            patientEditInfoView.setLocation(200, 200);
            patientInfo.setInEditInfoForm(BooklyApp.patientSelected);
        });

        patientMainView.btnRequestTurn.addActionListener(e -> tryOpenCreateAppointment());

        patientView.queueOption.addActionListener(e -> tryOpenQueue());
        
        patientView.exitMenuItem.addActionListener(e -> handlePatientLogout());
    }
    
    private void initWindowListener() {
        patientView.addWindowListener(new WindowAdapter() {
        @Override
        public void windowClosing(WindowEvent e) {
                handlePatientLogout();
                System.out.println("Sesión del paciente cerrada correctamente.");
            }
        });
    }


    private void tryOpenCreateAppointment() {
        Doctor doctor = activeDoctorHandler.getActiveDoctor();

        if (doctor == null) {
            modal.show("No hay un médico activo en este momento.", ModalTypeEnum.error);
            return;
        }

        activeDoctorHandler.refreshQueue();
        
        if (activeDoctorHandler.userAlreadyInQueue()) {
            modal.show("Ya tienes un turno en la cola. Espera a ser atendido.", ModalTypeEnum.warning);
            return;
        }
        
        activeDoctorHandler.loadGeneralInfo(
            createAppointmentView.doctorActive,
            createAppointmentView.doctorActiveSpecialty
        );

        showPanel.patientSession(createAppointmentView);
    }

    private void tryOpenQueue() {
        Doctor doctor = activeDoctorHandler.getActiveDoctor();

        if (doctor == null) {
            modal.show("No hay un médico activo en este momento.", ModalTypeEnum.error);
            return;
        }

        showPanel.patientSession(patientQueueView);

        activeDoctorHandler.loadGeneralInfo(
            patientQueueView.appointmentDoctorName,
            patientQueueView.appointmentDoctorSpecialty
        );

        activeDoctorHandler.loadAppointmentsQueue(patientQueueView.queuePanel);
        patientQueueView.selectDoctorTitle.setText(BooklyApp.patientSelected.getName());

        if (!activeDoctorHandler.userAlreadyInQueue()) {
            loadInfoAppointmentTurn.inPatientQueueView(null);
            return;
        }

        Appointment myAppointment = activeDoctorHandler.getAppointmentInQueue();

        Appointment attending = activeDoctorHandler.getAttendingAppointment();

        if (attending != null &&
            attending.getIdPatient() == bookly.BooklyApp.patientSelected.getId()) {
            loadInfoAppointmentTurn.inPatientQueueAttendingAppointmentView(attending);
            return;
        }

        loadInfoAppointmentTurn.inPatientQueueView(myAppointment);
    }
    
    private void handlePatientLogout() {
        if (!logout.logoutPatient()) return;

        Appointment appointmentInQueue = activeDoctorHandler.getAppointmentInQueue();
        Appointment attendingAppointment = activeDoctorHandler.getAttendingAppointment();

        if (attendingAppointment != null && attendingAppointment.getIdPatient() == BooklyApp.patientSelected.getId()) {
            int confirm = modal.confirm("Tienes una cita que está siendo atendida. Si cierras sesión, se cancelará. ¿Deseas continuar?");
            if (confirm == 1) return; 
            activeDoctorHandler.cancelAppointment(attendingAppointment.getId());
        } else if (appointmentInQueue != null) {
            activeDoctorHandler.cancelAppointment(appointmentInQueue.getId());
        }

        // Finalizar sesión
        patientView.dispose();
        mainFrameView.setVisible(true);
    }
    
}
