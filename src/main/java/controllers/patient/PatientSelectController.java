package controllers.patient;

import bookly.BooklyApp;
import entities.Patient;
import services.PatientService;
import utils.LoadData;
import utils.patient.PatientInfo;
import views.PatientChooseView;
import views.PatientView;
import views.PatientSelectView;

public class PatientSelectController {

    private final PatientChooseView patientChoose;
    private final PatientSelectView selectPatientView;
    private final PatientView patientView;
    private final PatientService patientService;
    private final PatientInfo loadPatientInfo;

    public PatientSelectController(
        PatientChooseView patientChoose,
        PatientSelectView selectPatientView, 
        PatientView patientView,
        PatientService patientService,
        PatientInfo loadPatientInfo
    ) {
        this.patientChoose = patientChoose;
        this.selectPatientView = selectPatientView;
        this.patientView = patientView;
        this.patientService = patientService;
        this.loadPatientInfo = loadPatientInfo;
        
        init();
        initListeners();
    }
    
    private void init() {
        LoadData.loadComboBox(selectPatientView.selectPatientCombo, patientService.getAllPatients());
    }
    
    private void initListeners() {
        selectPatientView.selectPatientBtnLogin.addActionListener(e -> {
            Patient patientSelected = (Patient) selectPatientView.selectPatientCombo.getSelectedItem();
            BooklyApp.patientSelected = patientSelected;
            loadPatientInfo.setInMainView(patientSelected);
            selectPatientView.dispose();
            patientView.setVisible(true);
        });
        
        selectPatientView.btnCancelSelectPatient.addActionListener(e -> {
            patientChoose.setVisible(true);
            selectPatientView.dispose();
        });
    }

}
