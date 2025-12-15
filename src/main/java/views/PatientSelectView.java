package views;

import constants.Colors;
import java.awt.Color;
import javax.swing.WindowConstants;
import views.components.Button;
import views.components.ImageCustom;
import views.components.Input;

public class PatientSelectView extends javax.swing.JFrame {

    private final Button buttonSetter = new Button();
    private final ImageCustom imageSetter = new ImageCustom();
    private final Input inputSetter = new Input();
    
    public PatientSelectView() {
        initComponents();
        init();
    }
    
    private void init() {
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        setSize(1100, 650);
        setLocationRelativeTo(null);
        
        selectPatientTitle.setForeground(Color.decode(Colors.mainColor));
        
        imageSetter.addImage(selectPatientImage, "/images/select-patient.png", selectPatientImage.getHeight());
        imageSetter.addImage(selectPatientLogo, "/images/logo.png", selectPatientLogo.getWidth());
        
        inputSetter.roundedComboBox(selectPatientCombo, Colors.whiteColor, Colors.textColor, Colors.borderInput, 12);
        
        buttonSetter.solidButton(selectPatientBtnLogin, Colors.mainColor, Colors.whiteColor, 14);
        buttonSetter.outlineButton(btnCancelSelectPatient, Colors.redColor, Colors.redColor);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        selectPatientImage = new javax.swing.JLabel();
        selectPatientTitle = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        selectPatientCombo = new javax.swing.JComboBox<>();
        selectPatientBtnLogin = new javax.swing.JButton();
        selectPatientLogo = new javax.swing.JLabel();
        btnCancelSelectPatient = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        selectPatientTitle.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        selectPatientTitle.setText("Selecciona Paciente");

        jLabel2.setText("Selecciona el paciente para dar seguimiento a las citas agendadas");

        selectPatientBtnLogin.setText("Seleccionar Paciente");

        btnCancelSelectPatient.setText("Cancelar");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(selectPatientTitle)
                    .addComponent(jLabel2)
                    .addComponent(selectPatientCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 522, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(selectPatientLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(selectPatientBtnLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnCancelSelectPatient, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 125, Short.MAX_VALUE)
                .addComponent(selectPatientImage, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(selectPatientLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(50, 50, 50)
                .addComponent(selectPatientTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addGap(45, 45, 45)
                .addComponent(selectPatientCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(selectPatientBtnLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancelSelectPatient, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(selectPatientImage, javax.swing.GroupLayout.DEFAULT_SIZE, 650, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnCancelSelectPatient;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    public javax.swing.JButton selectPatientBtnLogin;
    public javax.swing.JComboBox<String> selectPatientCombo;
    private javax.swing.JLabel selectPatientImage;
    private javax.swing.JLabel selectPatientLogo;
    private javax.swing.JLabel selectPatientTitle;
    // End of variables declaration//GEN-END:variables
}
