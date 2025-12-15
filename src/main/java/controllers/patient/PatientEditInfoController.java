package controllers.patient;

import bookly.BooklyApp;

import entities.Patient;

import interfaces.ModalTypeEnum;

import views.PatientEditInfoView;

import services.PatientService;

import utils.Modal;
import utils.patient.PatientInfo;

public class PatientEditInfoController {
    
    private final PatientEditInfoView patientEditInfoView;
    private final PatientService patientService;
    private final PatientInfo loadPatientInfo;
    private final Modal modal;

    public PatientEditInfoController(
        PatientEditInfoView patientEditInfoView, 
        PatientService patientService,
        PatientInfo loadPatientInfo,
        Modal modal
    ) {
        this.patientEditInfoView = patientEditInfoView;
        this.patientService = patientService;
        this.loadPatientInfo = loadPatientInfo;
        this.modal = modal;
        
        initListeners();
    }
    
    private void initListeners() {
        patientEditInfoView.btnCancelEditPatient.addActionListener(e -> closeEditPatientView());
    
        patientEditInfoView.btnEditPatient.addActionListener(e -> {
            updatePatient();
            closeEditPatientView();
        });
    }
    
    private void updatePatient() {
        String patientName = patientEditInfoView.editPatientName.getText();
        String patientPhone = patientEditInfoView.editPatientPhone.getText();
        
        if ( !isFormValid(patientName, patientPhone) ) return;
        
        Patient patient = new Patient(patientName, patientPhone);
        
        int patientId = BooklyApp.patientSelected.getId();
        
        boolean wasUpdated = patientService.updatePatient(patientId, patient);
        
        if ( !wasUpdated ) {
            modal.show("El paciente no pudo ser actualizado", ModalTypeEnum.error);
            return;
        }
        
        BooklyApp.patientSelected.setName(patientName);
        BooklyApp.patientSelected.setPhone(patientPhone);
        
        modal.show("Información actualizada exitosamente", ModalTypeEnum.success);
        loadPatientInfo.setInMainView(BooklyApp.patientSelected);
    }
    
    private void closeEditPatientView() {
        patientEditInfoView.dispose();
        clearEditForm();
    }
    
    private void clearEditForm() {
        patientEditInfoView.editPatientName.setText("");
        patientEditInfoView.editPatientPhone.setText("");
    }
    
    private boolean isFormValid(
        String patientName,
        String patientPhone
    ) {
        
        if ( patientName.trim().isEmpty() ) {
            modal.show("El nombre no puede quedar vacío", ModalTypeEnum.error);
            return false;
        }
        
        if ( patientPhone.trim().isEmpty() ) {
            modal.show("El teléfono no puede quedar vacío", ModalTypeEnum.error);
            return false;
        }
        
        return true;
    }
    
}
