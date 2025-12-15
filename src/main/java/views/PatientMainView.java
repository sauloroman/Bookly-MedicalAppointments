package views;

import constants.Colors;
import views.components.Button;
import views.components.ImageCustom;

public class PatientMainView extends javax.swing.JPanel {

    private final ImageCustom imageSetter = new ImageCustom();
    private final Button buttonSetter = new Button();

    public PatientMainView() {
        initComponents();
        init();
    }

    private void init() {
        imageSetter.addImage(homeImage, "/images/init.png", 800);
        imageSetter.addImage(homeLogo, "/images/logo.png", 65);
        
        buttonSetter.solidButton(btnRequestTurn, Colors.mainColor, Colors.whiteColor, 16);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        homeImage = new javax.swing.JLabel();
        homeLogo = new javax.swing.JLabel();
        selectDoctorTitle = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        patientName = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        patientStatus = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        patientPhone = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        patientRegisterDate = new javax.swing.JLabel();
        btnRequestTurn = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        patientId = new javax.swing.JLabel();

        mainPanel.setBackground(new java.awt.Color(255, 255, 255));

        homeImage.setPreferredSize(new java.awt.Dimension(460, 800));

        homeLogo.setPreferredSize(new java.awt.Dimension(65, 65));

        selectDoctorTitle.setFont(new java.awt.Font("Segoe UI", 1, 56)); // NOI18N
        selectDoctorTitle.setText("¡Bienvenido de vuelta!");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Nombre del paciente:");

        patientName.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        patientName.setForeground(new java.awt.Color(102, 102, 102));
        patientName.setText("Saulo Román Santillán Nava");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel3.setText("Estado:");

        patientStatus.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        patientStatus.setForeground(new java.awt.Color(102, 102, 102));
        patientStatus.setText("Activo");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel5.setText("Teléfono");

        patientPhone.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        patientPhone.setForeground(new java.awt.Color(102, 102, 102));
        patientPhone.setText("449-654-80-73");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel7.setText("Fecha registro:");

        patientRegisterDate.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        patientRegisterDate.setForeground(new java.awt.Color(102, 102, 102));
        patientRegisterDate.setText("25/11/25");

        btnRequestTurn.setText("Generar Cita");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel8.setText("Id:");

        patientId.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        patientId.setForeground(new java.awt.Color(102, 102, 102));
        patientId.setText("12");

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addComponent(homeImage, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGap(85, 85, 85)
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(mainPanelLayout.createSequentialGroup()
                                    .addComponent(jLabel1)
                                    .addGap(18, 18, 18)
                                    .addComponent(patientName))
                                .addGroup(mainPanelLayout.createSequentialGroup()
                                    .addComponent(jLabel3)
                                    .addGap(18, 18, 18)
                                    .addComponent(patientStatus))
                                .addGroup(mainPanelLayout.createSequentialGroup()
                                    .addComponent(jLabel5)
                                    .addGap(18, 18, 18)
                                    .addComponent(patientPhone))
                                .addGroup(mainPanelLayout.createSequentialGroup()
                                    .addComponent(jLabel7)
                                    .addGap(18, 18, 18)
                                    .addComponent(patientRegisterDate))
                                .addComponent(btnRequestTurn, javax.swing.GroupLayout.PREFERRED_SIZE, 579, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(mainPanelLayout.createSequentialGroup()
                                    .addComponent(jLabel8)
                                    .addGap(18, 18, 18)
                                    .addComponent(patientId)))
                            .addComponent(selectDoctorTitle))
                        .addContainerGap(283, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(homeLogo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(96, 96, 96))))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(homeImage, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(homeLogo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(selectDoctorTitle)
                .addGap(58, 58, 58)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(patientName))
                .addGap(18, 18, 18)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(patientStatus))
                .addGap(18, 18, 18)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(patientPhone))
                .addGap(18, 18, 18)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(patientRegisterDate))
                .addGap(18, 18, 18)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(patientId))
                .addGap(66, 66, 66)
                .addComponent(btnRequestTurn, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(mainPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnRequestTurn;
    public javax.swing.JLabel homeImage;
    public javax.swing.JLabel homeLogo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    public javax.swing.JPanel mainPanel;
    public javax.swing.JLabel patientId;
    public javax.swing.JLabel patientName;
    public javax.swing.JLabel patientPhone;
    public javax.swing.JLabel patientRegisterDate;
    public javax.swing.JLabel patientStatus;
    private javax.swing.JLabel selectDoctorTitle;
    // End of variables declaration//GEN-END:variables
}
