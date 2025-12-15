package bookly;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

import interfaces.RoleEnum;

import controllers.patient.PatientController;
import controllers.role.RoleController;
import controllers.doctor.DoctorController;
import controllers.doctor.DoctorEditInfoController;
import controllers.doctor.DoctorQueueController;
import controllers.doctor.DoctorSelectController;
import controllers.patient.PatientChooseController;
import controllers.patient.PatientCreateAppointmentController;
import controllers.patient.PatientCreateController;
import controllers.patient.PatientEditInfoController;
import controllers.patient.PatientQueueController;
import controllers.patient.PatientSelectController;

import entities.Doctor;
import entities.Patient;

import models.AppointmentDAO;
import models.DoctorDAO;
import models.DoctorSessionDAO;
import models.PatientDAO;

import services.DoctorService;
import services.PatientService;
import services.AppointmentQueueService;
import services.AppointmentService;
import services.DoctorSessionService;
import utils.Logout;
import utils.Modal;

import utils.ShowPanel;
import utils.appointment.LoadInfoAppointmentTurn;
import utils.doctor.ActiveDoctorHandler;
import utils.doctor.DoctorInfo;
import utils.patient.PatientInfo;
import utils.patient.RenderAppointmentTable;

import views.MainFrameView;
import views.PatientCreateAppointmentView;
import views.PatientHistoryAppointmentsView;
import views.PatientMainView;
import views.PatientView;
import views.DoctorSelectView;
import views.PatientSelectView;
import views.DoctorEditInfoView;
import views.DoctorHistoryAppointmentsView;
import views.DoctorMainView;
import views.DoctorQueueView;
import views.DoctorView;
import views.PatientChooseView;
import views.PatientCreateNewView;
import views.PatientEditInfoView;
import views.PatientQueueView;

public class BooklyApp {
    
    public static RoleEnum role = null;
    public static Doctor doctorSelected = null;
    public static Patient patientSelected = null;
    
    public static void flatlaf() {
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (UnsupportedLookAndFeelException ex) {
            System.err.println("Error al aplicar FlatLaf: " + ex.getMessage());
        }
    }
    
    public static void main(String[] args) {
        flatlaf();
        
        // Models
        DoctorDAO doctorDAO = new DoctorDAO();
        PatientDAO patientDAO = new PatientDAO();
        AppointmentDAO appointmentDAO = new AppointmentDAO();
        DoctorSessionDAO doctorSessionDAO = new DoctorSessionDAO();
        
        // Services
        DoctorService doctorService = new DoctorService(doctorDAO);
        DoctorSessionService doctorSessionService = new DoctorSessionService(doctorSessionDAO);
        PatientService patientService = new PatientService(patientDAO);
        AppointmentService appointmentService = new AppointmentService(appointmentDAO);
        AppointmentQueueService appointmentQueueService = new AppointmentQueueService(appointmentDAO);
        
        // Views
        DoctorSelectView doctorSelectView = new DoctorSelectView();
        DoctorView doctorView = new DoctorView();
        DoctorMainView doctorMainView = new DoctorMainView();
        DoctorQueueView doctorQueueView = new DoctorQueueView();
        DoctorEditInfoView doctorEditInfoView = new DoctorEditInfoView();
        DoctorHistoryAppointmentsView doctorHistoryAppointmentsView = new DoctorHistoryAppointmentsView();
        
        PatientSelectView patientSelectView = new PatientSelectView();
        PatientChooseView patientChooseView = new PatientChooseView();
        PatientCreateNewView patientCreateView = new PatientCreateNewView();
        PatientView patientView = new PatientView();
        PatientMainView patientMainView = new PatientMainView();
        PatientQueueView patientQueueView = new PatientQueueView();
        PatientEditInfoView patientEditInfoView = new PatientEditInfoView();
        PatientCreateAppointmentView createAppointmentView = new PatientCreateAppointmentView();
        PatientHistoryAppointmentsView patientHistoryAppointmentsView = new PatientHistoryAppointmentsView();
        
        MainFrameView mainView = new MainFrameView();

        // Utils
        Modal modal = new Modal("Bookly");

        RenderAppointmentTable renderAppointmentTable = new RenderAppointmentTable(
            doctorHistoryAppointmentsView, 
            patientHistoryAppointmentsView, 
            doctorService, 
            patientService
        );
        
        ActiveDoctorHandler activeDoctorHandler = new ActiveDoctorHandler(
            doctorMainView,
            doctorSessionService, 
            doctorService, 
            appointmentQueueService,
            patientService
        );
        
        LoadInfoAppointmentTurn loadInfoAppointmentTurn = new LoadInfoAppointmentTurn(
            patientQueueView, 
            doctorQueueView, 
            patientService
        );
        
        DoctorInfo doctorInfo = new DoctorInfo(
            doctorMainView, 
            doctorEditInfoView, 
            doctorHistoryAppointmentsView, 
            appointmentService
        );
        
        PatientInfo patientInfo = new PatientInfo(
            patientMainView, 
            patientEditInfoView, 
            patientHistoryAppointmentsView, 
            appointmentService
        );
        
        ShowPanel showPanel = new ShowPanel(
            patientView, 
            doctorView
        );
        
        Logout logout = new Logout(
            appointmentQueueService, 
            modal
        );
        
        // Controllers
        new DoctorController(
            mainView,
            doctorView, 
            doctorMainView, 
            doctorEditInfoView, 
            doctorHistoryAppointmentsView,
            doctorQueueView, 
            doctorSessionService,
            appointmentService, 
            activeDoctorHandler, 
            renderAppointmentTable, 
            showPanel, 
            doctorInfo,
            logout,
            modal
        );
        
        new DoctorSelectController(
            mainView, 
            doctorView, 
            doctorSelectView, 
            doctorService, 
            doctorSessionService, 
            appointmentQueueService, 
            doctorInfo
        );
        
        new DoctorQueueController(
            doctorQueueView, 
            activeDoctorHandler, 
            loadInfoAppointmentTurn,
            modal
        );     
        
        new DoctorEditInfoController(
            doctorEditInfoView, 
            doctorService, 
            activeDoctorHandler,
            modal
        );
        
        new RoleController(
            mainView, 
            doctorSelectView,
            patientChooseView
        );
        
        new PatientChooseController(
            mainView, 
            patientChooseView, 
            patientSelectView, 
            patientCreateView
        );
        
        new PatientCreateController(
            patientChooseView, 
            patientCreateView, 
            patientSelectView, 
            patientService
        );
        
        new PatientSelectController(
            patientChooseView, 
            patientSelectView, 
            patientView, 
            patientService,
            patientInfo
        );
        
        new PatientCreateAppointmentController(
            createAppointmentView, 
            patientQueueView, 
            appointmentService, 
            appointmentQueueService, 
            activeDoctorHandler, 
            loadInfoAppointmentTurn,
            showPanel,
            modal
        );
        
        new PatientController(
            mainView,
            patientView, 
            patientMainView, 
            patientQueueView, 
            createAppointmentView, 
            patientEditInfoView, 
            patientHistoryAppointmentsView, 
            appointmentService, 
            renderAppointmentTable, 
            activeDoctorHandler, 
            loadInfoAppointmentTurn, 
            patientInfo, 
            showPanel,
            logout,
            modal
        );
        
        new PatientQueueController(
            patientQueueView, 
            activeDoctorHandler, 
            loadInfoAppointmentTurn,
            modal
        );
        
        new PatientEditInfoController(
            patientEditInfoView, 
            patientService,
            patientInfo,
            modal
        );        
        
        mainView.setVisible(true);
    }
}



