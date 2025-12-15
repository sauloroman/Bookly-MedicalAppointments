package controllers.patient;

import entities.Patient;
import interfaces.ModalTypeEnum;
import services.PatientService;
import utils.LoadData;
import utils.Modal;
import views.PatientChooseView;
import views.PatientCreateNewView;
import views.PatientSelectView;

public class PatientCreateController {
    
    private final PatientChooseView patientChoose;
    private final PatientCreateNewView patientCreateView;
    private final PatientSelectView selectPatientView;
    private final PatientService patientService;
    private final Modal modal = new Modal("Bookly - Crear Nuevo Usuario");

    public PatientCreateController(
        PatientChooseView patientChoose,
        PatientCreateNewView patientCreateView,
        PatientSelectView selectPatientView,
        PatientService patientService
    ) {
        this.patientChoose = patientChoose;
        this.patientCreateView = patientCreateView;
        this.selectPatientView = selectPatientView;
        this.patientService = patientService;
        initListeners();
    }
    
    private void initListeners() {
        patientCreateView.btnRegisterUser.addActionListener(e -> registerNewUser());
        patientCreateView.btnCancelCreateUser.addActionListener(e -> {
            patientCreateView.dispose();
            patientChoose.setVisible(true);
        });
    }
    
    private void registerNewUser() {
        String name = patientCreateView.registerName.getText();
        String phone = patientCreateView.registerPhone.getText();
        
        if (!isFormValid(name, phone)) return;
        
        Patient newPatient = new Patient(name, phone);
        
        if ( !patientService.savePatient(newPatient) ) {
            modal.show("No se pudo crear el usuario", ModalTypeEnum.error);
            return;
        }
        
        modal.show("Usuario creado exitosamente", ModalTypeEnum.success);
        LoadData.loadComboBox(selectPatientView.selectPatientCombo, patientService.getAllPatients());
        
        selectPatientView.setVisible(true);
        patientCreateView.dispose();
    }
    
    private boolean isFormValid(String name, String phone) {
        if ( name == null || name.trim().isEmpty() ) {
            modal.show("El nombre es obligatorio", ModalTypeEnum.warning);
            return false;
        }
        
        if ( phone == null || phone.trim().isEmpty() ) {
            modal.show("El teléfono es obligatorio", ModalTypeEnum.warning);
            return false;
        }
        
        return true;
    }
    
}
