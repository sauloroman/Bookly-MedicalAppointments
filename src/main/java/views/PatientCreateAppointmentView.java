package views;

import constants.Colors;
import views.components.Button;
import views.components.ImageCustom;
import views.components.Input;

public class PatientCreateAppointmentView extends javax.swing.JPanel {
    private final Button buttonSetter = new Button();
    private final ImageCustom imageSetter = new ImageCustom();
    private final Input inputSetter = new Input(); 
    
    public PatientCreateAppointmentView() {
        initComponents();
        init();
    }
    
    private void init() {
        inputSetter.roundedArea(reasonAppointment, Colors.borderInput, 12);
        imageSetter.addImage(homeImage, "/images/create-appointment-image.png", 900);
        imageSetter.addImage(homeLogo, "/images/logo.png", 65);
        buttonSetter.solidButton(btnRegisterAppointment, Colors.mainColor, Colors.whiteColor, 14);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        homeLogo = new javax.swing.JLabel();
        selectDoctorTitle = new javax.swing.JLabel();
        patientName3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        reasonAppointment = new javax.swing.JTextArea();
        btnRegisterAppointment = new javax.swing.JButton();
        homeImage = new javax.swing.JLabel();
        doctorActive = new javax.swing.JLabel();
        doctorActiveSpecialty = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));

        homeLogo.setPreferredSize(new java.awt.Dimension(65, 65));

        selectDoctorTitle.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        selectDoctorTitle.setText("Crear Nueva Cita");

        patientName3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        patientName3.setForeground(new java.awt.Color(102, 102, 102));
        patientName3.setText("Motivo de la consulta");

        reasonAppointment.setColumns(20);
        reasonAppointment.setRows(5);
        jScrollPane1.setViewportView(reasonAppointment);

        btnRegisterAppointment.setText("Registrar Cita");
        btnRegisterAppointment.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        doctorActive.setBackground(new java.awt.Color(102, 0, 102));
        doctorActive.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        doctorActive.setForeground(new java.awt.Color(255, 255, 255));
        doctorActive.setText("Doctor Activo: No disponible");
        doctorActive.setOpaque(true);

        doctorActiveSpecialty.setBackground(new java.awt.Color(102, 0, 102));
        doctorActiveSpecialty.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        doctorActiveSpecialty.setForeground(new java.awt.Color(255, 255, 255));
        doctorActiveSpecialty.setText("Especialidad: No disponible");
        doctorActiveSpecialty.setOpaque(true);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(55, 55, 55)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(btnRegisterAppointment, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 669, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(doctorActive)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(homeLogo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(66, 66, 66))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(selectDoctorTitle)
                            .addComponent(patientName3)
                            .addComponent(doctorActiveSpecialty))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(homeImage, javax.swing.GroupLayout.PREFERRED_SIZE, 510, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(homeLogo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(doctorActive))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(doctorActiveSpecialty)
                .addGap(40, 40, 40)
                .addComponent(selectDoctorTitle)
                .addGap(40, 40, 40)
                .addComponent(patientName3)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnRegisterAppointment, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(212, Short.MAX_VALUE))
            .addComponent(homeImage, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnRegisterAppointment;
    public javax.swing.JLabel doctorActive;
    public javax.swing.JLabel doctorActiveSpecialty;
    public javax.swing.JLabel homeImage;
    public javax.swing.JLabel homeLogo;
    private javax.swing.JScrollPane jScrollPane1;
    public javax.swing.JLabel patientName3;
    public javax.swing.JTextArea reasonAppointment;
    private javax.swing.JLabel selectDoctorTitle;
    // End of variables declaration//GEN-END:variables
}
