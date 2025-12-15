package utils;

import java.awt.BorderLayout;
import javax.swing.JPanel;
import views.DoctorView;
import views.PatientView;

public class ShowPanel {
    
    private final PatientView patientView;
    private final DoctorView doctorView;

    public ShowPanel(PatientView patientView, DoctorView doctorView) {
        this.patientView = patientView;
        this.doctorView = doctorView;
    }
    
    public void patientSession(JPanel panel) {
        patientView.mainPanel.removeAll();
        patientView.mainPanel.add(panel, BorderLayout.CENTER);
        patientView.mainPanel.revalidate();
        patientView.mainPanel.repaint();
    }
    
    public void doctorSession(JPanel panel) {
        doctorView.mainPanel.removeAll();
        doctorView.mainPanel.add(panel, BorderLayout.CENTER);
        doctorView.mainPanel.revalidate();
        doctorView.mainPanel.repaint();
    }
    
}
