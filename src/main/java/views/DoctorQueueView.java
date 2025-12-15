package views;

import constants.Colors;
import javax.swing.BoxLayout;
import views.components.Button;
import views.components.ImageCustom;

public class DoctorQueueView extends javax.swing.JPanel {

    private final Button buttonSetter = new Button();
    private final ImageCustom imageSetter = new ImageCustom();

    public DoctorQueueView() {
        initComponents();
        fixQueuePanelLayout();
        init();
    }
    
    private void init() {
        buttonSetter.solidButton(btnAttendNextPacient, Colors.blackColor, Colors.whiteColor, 14);
        buttonSetter.solidButton(btnFinishAppointment, Colors.blackColor, Colors.whiteColor, 14);
        buttonSetter.outlineButton(btnCancelAppointments, Colors.redColor, Colors.redColor);
        imageSetter.addImage(logo, "/images/logo.png", 65);
    }
    
    private void fixQueuePanelLayout() {
        queuePanel.removeAll();
        queuePanel.setLayout(new BoxLayout(queuePanel, BoxLayout.Y_AXIS));
        queuePanel.revalidate();
        queuePanel.repaint();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        selectDoctorTitle = new javax.swing.JLabel();
        logo = new javax.swing.JLabel();
        panelAppointment = new javax.swing.JPanel();
        doctoAppointmentTurn = new javax.swing.JLabel();
        doctoAppointmentStatus = new javax.swing.JLabel();
        doctoAppointmentName = new javax.swing.JLabel();
        doctoAppointmentPhone = new javax.swing.JLabel();
        doctoAppointmentHour = new javax.swing.JLabel();
        doctoAppointmentReason = new javax.swing.JLabel();
        scrollPane = new javax.swing.JScrollPane();
        queuePanel = new javax.swing.JPanel();
        btnFinishAppointment = new javax.swing.JButton();
        btnAttendNextPacient = new javax.swing.JButton();
        btnCancelAppointments = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        timerLabel = new javax.swing.JLabel();

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        selectDoctorTitle.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        selectDoctorTitle.setText("Pacientes por Atender");

        doctoAppointmentTurn.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        doctoAppointmentTurn.setText("Turno: --");

        doctoAppointmentStatus.setBackground(new java.awt.Color(204, 153, 255));
        doctoAppointmentStatus.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        doctoAppointmentStatus.setText("SIN ATENDER");
        doctoAppointmentStatus.setOpaque(true);

        doctoAppointmentName.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        doctoAppointmentName.setForeground(new java.awt.Color(51, 51, 51));
        doctoAppointmentName.setText("Paciente: Ninguno");

        doctoAppointmentPhone.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        doctoAppointmentPhone.setForeground(new java.awt.Color(51, 51, 51));
        doctoAppointmentPhone.setText("Teléfono: XXX-XX-XX");

        doctoAppointmentHour.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        doctoAppointmentHour.setForeground(new java.awt.Color(51, 51, 51));
        doctoAppointmentHour.setText("Hora: XX:XX");

        doctoAppointmentReason.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        doctoAppointmentReason.setForeground(new java.awt.Color(51, 51, 51));
        doctoAppointmentReason.setText("Motivo: Sin Motivo");

        javax.swing.GroupLayout panelAppointmentLayout = new javax.swing.GroupLayout(panelAppointment);
        panelAppointment.setLayout(panelAppointmentLayout);
        panelAppointmentLayout.setHorizontalGroup(
            panelAppointmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAppointmentLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(panelAppointmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(doctoAppointmentTurn)
                    .addComponent(doctoAppointmentStatus))
                .addGap(76, 76, 76)
                .addGroup(panelAppointmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(doctoAppointmentReason)
                    .addComponent(doctoAppointmentHour)
                    .addComponent(doctoAppointmentPhone)
                    .addComponent(doctoAppointmentName))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelAppointmentLayout.setVerticalGroup(
            panelAppointmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelAppointmentLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(panelAppointmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(doctoAppointmentTurn)
                    .addComponent(doctoAppointmentName))
                .addGap(18, 18, 18)
                .addGroup(panelAppointmentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(doctoAppointmentStatus)
                    .addComponent(doctoAppointmentPhone))
                .addGap(18, 18, 18)
                .addComponent(doctoAppointmentReason)
                .addGap(18, 18, 18)
                .addComponent(doctoAppointmentHour)
                .addContainerGap(66, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout queuePanelLayout = new javax.swing.GroupLayout(queuePanel);
        queuePanel.setLayout(queuePanelLayout);
        queuePanelLayout.setHorizontalGroup(
            queuePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 600, Short.MAX_VALUE)
        );
        queuePanelLayout.setVerticalGroup(
            queuePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 706, Short.MAX_VALUE)
        );

        scrollPane.setViewportView(queuePanel);

        btnFinishAppointment.setText("Finalizar Cita");
        btnFinishAppointment.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnAttendNextPacient.setText("Atender Paciente Siguiente");
        btnAttendNextPacient.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        btnCancelAppointments.setText("Cancelar Citas");
        btnCancelAppointments.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setText("Actualizando cola en:");

        timerLabel.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        timerLabel.setText("00:05");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnCancelAppointments, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(btnAttendNextPacient, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnFinishAppointment, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(58, 58, 58)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(selectDoctorTitle)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 293, Short.MAX_VALUE)
                                        .addComponent(logo, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(panelAppointment, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel1)
                                            .addComponent(timerLabel))
                                        .addGap(0, 0, Short.MAX_VALUE)))))
                        .addGap(53, 53, 53))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(logo, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(selectDoctorTitle))
                        .addGap(38, 38, 38)
                        .addComponent(panelAppointment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnFinishAppointment, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(47, 47, 47)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(timerLabel))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(scrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 570, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(btnAttendNextPacient, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnCancelAppointments, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(80, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnAttendNextPacient;
    public javax.swing.JButton btnCancelAppointments;
    public javax.swing.JButton btnFinishAppointment;
    public javax.swing.JLabel doctoAppointmentHour;
    public javax.swing.JLabel doctoAppointmentName;
    public javax.swing.JLabel doctoAppointmentPhone;
    public javax.swing.JLabel doctoAppointmentReason;
    public javax.swing.JLabel doctoAppointmentStatus;
    public javax.swing.JLabel doctoAppointmentTurn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel logo;
    public javax.swing.JPanel panelAppointment;
    public javax.swing.JPanel queuePanel;
    private javax.swing.JScrollPane scrollPane;
    private javax.swing.JLabel selectDoctorTitle;
    public javax.swing.JLabel timerLabel;
    // End of variables declaration//GEN-END:variables
}
