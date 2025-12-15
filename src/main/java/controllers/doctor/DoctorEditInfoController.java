package controllers.doctor;

import bookly.BooklyApp;
import entities.Doctor;
import interfaces.ModalTypeEnum;
import services.DoctorService;
import utils.Modal;
import utils.doctor.ActiveDoctorHandler;
import views.DoctorEditInfoView;

public class DoctorEditInfoController {
    
    private final DoctorEditInfoView doctorEditInfoView;
    private final DoctorService doctorService;
    private final ActiveDoctorHandler activeDoctorHandler; 
    private final Modal modal;
    
    public DoctorEditInfoController(
        DoctorEditInfoView doctorEditInfoView,
        DoctorService doctorService,
        ActiveDoctorHandler activeDoctorHandler,
        Modal modal
    ) {
        this.doctorEditInfoView = doctorEditInfoView;
        this.doctorService = doctorService;
        this.activeDoctorHandler = activeDoctorHandler;
        this.modal = modal;
        
        initListeners();
    }
    
    private void initListeners() {
        doctorEditInfoView.btnCancelEditDoctor.addActionListener(e -> closeEditDoctorView());
        
        doctorEditInfoView.btnEditDoctor.addActionListener(e -> {
            updateDoctor();
            closeEditDoctorView();
        });
    }
    
    private void closeEditDoctorView() {
        doctorEditInfoView.dispose();
        clearEditForm();
    }
    
    private void clearEditForm() {
        doctorEditInfoView.editDoctorName.setText("");
        doctorEditInfoView.editDoctorEmail.setText("");
        doctorEditInfoView.editDoctorPhone.setText("");
        doctorEditInfoView.editDoctorSpecialty.setText("");
    }
    
    private void updateDoctor() {
        String doctorName = doctorEditInfoView.editDoctorName.getText();
        String doctorSpecialty = doctorEditInfoView.editDoctorSpecialty.getText();
        String doctorPhone = doctorEditInfoView.editDoctorPhone.getText();
        String doctorEmail = doctorEditInfoView.editDoctorEmail.getText();
        
        if ( !isFormValid(doctorName, doctorSpecialty, doctorPhone, doctorEmail)) return;
        
        Doctor doctor = new Doctor(
            doctorName,
            doctorSpecialty,
            doctorPhone,
            doctorEmail
        );
        
        int doctorId = BooklyApp.doctorSelected.getId();
        
        boolean wasUpdated = doctorService.update(doctorId, doctor);
        
        if ( !wasUpdated ) {
            modal.show("El doctor no pudo ser actualizado", ModalTypeEnum.error);
            return;
        }
        
        BooklyApp.doctorSelected.setName(doctorName);
        BooklyApp.doctorSelected.setEmail(doctorEmail);
        BooklyApp.doctorSelected.setPhone(doctorPhone);
        BooklyApp.doctorSelected.setSpecialty(doctorSpecialty);
        
        activeDoctorHandler.updateInfoInMainView(BooklyApp.doctorSelected);
        modal.show("Información actualizada correctamente", ModalTypeEnum.success);
    }
    
    private boolean isFormValid(
            String doctorName,
            String doctorSpecialty,
            String doctorPhone,
            String doctorEmail
    ) {
        
        if ( doctorName.trim().isEmpty() ) {
            modal.show("El nombre no puede quedar vacío", ModalTypeEnum.warning);
            return false;
        }
        
        if ( doctorSpecialty.trim().isEmpty() ) {
            modal.show("La especialidad no puede quedar vacío", ModalTypeEnum.warning);
            return false;
        }
        
        if ( doctorPhone.trim().isEmpty() ) {
            modal.show("El teléfono no puede quedar vacío", ModalTypeEnum.warning);
            return false;
        }
        
        if ( doctorEmail.trim().isEmpty() ) {
            modal.show("El correo no puede quedar vacío", ModalTypeEnum.warning);
            return false;
        }
        
        return true;
    }
    
}
