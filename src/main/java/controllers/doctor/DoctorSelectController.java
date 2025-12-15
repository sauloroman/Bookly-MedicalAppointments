package controllers.doctor;

import bookly.BooklyApp;

import entities.Doctor;

import services.AppointmentQueueService;
import services.DoctorService;
import services.DoctorSessionService;

import utils.LoadData;
import utils.doctor.DoctorInfo;

import views.DoctorView;
import views.MainFrameView;
import views.DoctorSelectView;

public class DoctorSelectController {

    private final MainFrameView mainView;
    private final DoctorView doctorView;
    private final DoctorSelectView selectDoctorView;

    private final DoctorService doctorService;
    private final DoctorSessionService doctorSessionService;
    private final AppointmentQueueService appointmentQueueService;
    private final DoctorInfo doctorInfo;

    public DoctorSelectController(
        MainFrameView mainView,
        DoctorView doctorView,
        DoctorSelectView selectDoctorView,
        DoctorService doctorService,
        DoctorSessionService doctorSessionService,
        AppointmentQueueService appointmentQueueService,
        DoctorInfo doctorInfo
    ) {
        this.mainView = mainView;
        this.doctorView = doctorView;
        this.selectDoctorView = selectDoctorView;
        this.doctorService = doctorService;
        this.doctorSessionService = doctorSessionService;
        this.appointmentQueueService = appointmentQueueService;
        this.doctorInfo = doctorInfo;

        init();
        initListeners();
    }

    private void init() {
        LoadData.loadComboBox(
            selectDoctorView.doctorsCombo,
            doctorService.getAllDoctors()
        );
    }

    private void initListeners() {
        selectDoctorView.selectDoctorBtnLogin.addActionListener(e -> {
            Doctor doctor = (Doctor) selectDoctorView.doctorsCombo.getSelectedItem();
            if (doctor == null) return;
            BooklyApp.doctorSelected = doctor;
            doctorSessionService.startDoctorSession(doctor.getId());
            doctorInfo.setInMainView(doctor);
            appointmentQueueService.initializeQueue(doctor.getId());
            selectDoctorView.dispose();
            doctorView.setVisible(true);
        });

        selectDoctorView.btnCancel.addActionListener(e -> {
            selectDoctorView.dispose();
            mainView.setVisible(true);
        });
    }

}
