package controllers.role;

import bookly.BooklyApp;
import interfaces.ModalTypeEnum;
import interfaces.RoleEnum;
import utils.InputReader;
import views.MainFrameView;
import views.DoctorSelectView;
import utils.Modal;
import views.PatientChooseView;

public class RoleController {
    
    private final MainFrameView mainFrameView;
    private final PatientChooseView patientChoose;
    private final DoctorSelectView selectDoctorView;
    private final Modal modal = new Modal("Bookly App - Rol");

    public RoleController(
        MainFrameView mainFrameView, 
        DoctorSelectView selectDoctorView,
        PatientChooseView patientChoose
    ) {
        this.mainFrameView = mainFrameView;
        this.patientChoose = patientChoose;
        this.selectDoctorView = selectDoctorView;
        initListeners();
    }
    
    private void initListeners() {
        initListenersMainFrameView();
    }
    
    private void initListenersMainFrameView() {
        mainFrameView.loginBtnLogin.addActionListener(e -> checkRoleSelected());
    }
    
    private void checkRoleSelected() {
        String roleSelected = InputReader.fromComboBox(
            mainFrameView.loginTypeRole, "Selecciona un rol"
        );
        
        if ( roleSelected == null ) {
            modal.show("Seleccione un rol para iniciar", ModalTypeEnum.warning);
            return;
        }
        
        mainFrameView.dispose();
        
        if (roleSelected.equals("Doctor")) {
            selectDoctorView.setVisible(true);
        } else {
            patientChoose.setVisible(true);
        }
        
        BooklyApp.role = RoleEnum.valueOf(roleSelected.toLowerCase());
    }
    
}
