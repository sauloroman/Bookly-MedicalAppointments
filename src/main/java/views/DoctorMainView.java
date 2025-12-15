package views;

import views.components.ImageCustom;

public class DoctorMainView extends javax.swing.JPanel {

    private final ImageCustom imageSetter = new ImageCustom();

    public DoctorMainView() {
        initComponents();
        init();
    }

    private void init() {
        imageSetter.addImage(homeImage, "/images/init-doctor.png", 800);
        imageSetter.addImage(homeLogo, "/images/logo.png", 65);        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        homeImage = new javax.swing.JLabel();
        homeLogo = new javax.swing.JLabel();
        selectDoctorTitle = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        doctorName = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        doctorSpecialty = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        doctorPhone = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        doctorEmail = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        doctorId = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        doctorStatus = new javax.swing.JLabel();

        mainPanel.setBackground(new java.awt.Color(255, 255, 255));

        homeImage.setPreferredSize(new java.awt.Dimension(460, 800));

        homeLogo.setPreferredSize(new java.awt.Dimension(65, 65));

        selectDoctorTitle.setFont(new java.awt.Font("Segoe UI", 1, 56)); // NOI18N
        selectDoctorTitle.setText("¡Bienvenido de vuelta!");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setText("Nombre del doctor:");

        doctorName.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        doctorName.setForeground(new java.awt.Color(102, 102, 102));
        doctorName.setText("Saulo Román Santillán Nava");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel3.setText("Especialidad:");

        doctorSpecialty.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        doctorSpecialty.setForeground(new java.awt.Color(102, 102, 102));
        doctorSpecialty.setText("Cirujano General");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel5.setText("Teléfono");

        doctorPhone.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        doctorPhone.setForeground(new java.awt.Color(102, 102, 102));
        doctorPhone.setText("449-654-80-73");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel7.setText("Email");

        doctorEmail.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        doctorEmail.setForeground(new java.awt.Color(102, 102, 102));
        doctorEmail.setText("doctor@correo.com");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel8.setText("Id:");

        doctorId.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        doctorId.setForeground(new java.awt.Color(102, 102, 102));
        doctorId.setText("12");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel9.setText("Estado");

        doctorStatus.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        doctorStatus.setForeground(new java.awt.Color(102, 102, 102));
        doctorStatus.setText("Activo");

        javax.swing.GroupLayout mainPanelLayout = new javax.swing.GroupLayout(mainPanel);
        mainPanel.setLayout(mainPanelLayout);
        mainPanelLayout.setHorizontalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addComponent(homeImage, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, mainPanelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(homeLogo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(96, 96, 96))
                    .addGroup(mainPanelLayout.createSequentialGroup()
                        .addGap(119, 119, 119)
                        .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(mainPanelLayout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(18, 18, 18)
                                .addComponent(doctorName))
                            .addGroup(mainPanelLayout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(18, 18, 18)
                                .addComponent(doctorSpecialty))
                            .addGroup(mainPanelLayout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addGap(18, 18, 18)
                                .addComponent(doctorPhone))
                            .addGroup(mainPanelLayout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addGap(18, 18, 18)
                                .addComponent(doctorEmail))
                            .addGroup(mainPanelLayout.createSequentialGroup()
                                .addComponent(jLabel8)
                                .addGap(18, 18, 18)
                                .addComponent(doctorId))
                            .addGroup(mainPanelLayout.createSequentialGroup()
                                .addComponent(jLabel9)
                                .addGap(18, 18, 18)
                                .addComponent(doctorStatus))
                            .addComponent(selectDoctorTitle))
                        .addContainerGap(249, Short.MAX_VALUE))))
        );
        mainPanelLayout.setVerticalGroup(
            mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(homeImage, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(mainPanelLayout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(homeLogo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(22, 22, 22)
                .addComponent(selectDoctorTitle)
                .addGap(62, 62, 62)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(doctorName))
                .addGap(18, 18, 18)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(doctorSpecialty))
                .addGap(18, 18, 18)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(doctorPhone))
                .addGap(18, 18, 18)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(doctorEmail))
                .addGap(18, 18, 18)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(doctorStatus))
                .addGap(18, 18, 18)
                .addGroup(mainPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(doctorId))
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
    public javax.swing.JLabel doctorEmail;
    public javax.swing.JLabel doctorId;
    public javax.swing.JLabel doctorName;
    public javax.swing.JLabel doctorPhone;
    public javax.swing.JLabel doctorSpecialty;
    public javax.swing.JLabel doctorStatus;
    public javax.swing.JLabel homeImage;
    public javax.swing.JLabel homeLogo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    public javax.swing.JPanel mainPanel;
    private javax.swing.JLabel selectDoctorTitle;
    // End of variables declaration//GEN-END:variables
}
