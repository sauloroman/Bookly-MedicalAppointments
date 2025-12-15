package controllers.patient;

import views.MainFrameView;
import views.PatientChooseView;
import views.PatientCreateNewView;
import views.PatientSelectView;

public class PatientChooseController {
    
    private final MainFrameView mainView;
    private final PatientChooseView patientChooseView;
    private final PatientSelectView selectPatientView;
    private final PatientCreateNewView patientCreateView;

    public PatientChooseController(
        MainFrameView mainView,
        PatientChooseView patientChooseView,
        PatientSelectView selectPatientView, 
        PatientCreateNewView patientCreateView
    ) {
        this.mainView = mainView;
        this.patientChooseView = patientChooseView;
        this.selectPatientView = selectPatientView;
        this.patientCreateView = patientCreateView;
        initListeners();
    }
    
    private void initListeners() {
        patientChooseView.btnCreatePatient.addActionListener(e -> {
            patientCreateView.setVisible(true);
            patientChooseView.dispose();
        });
        
        patientChooseView.btnSelectPatient.addActionListener(e -> {
            selectPatientView.setVisible(true);
            patientChooseView.dispose();
        });
        
        patientChooseView.btnReturn.addActionListener(e -> {
            mainView.setVisible(true);
            patientChooseView.dispose();
        });
    }
    
}
