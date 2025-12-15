package views;

import constants.Colors;
import java.awt.Color;
import javax.swing.WindowConstants;
import views.components.Button;
import views.components.ImageCustom;
import views.components.Input;

public class PatientCreateNewView extends javax.swing.JFrame {

    private final Button buttonSetter = new Button();
    private final ImageCustom imageSetter = new ImageCustom();
    private final Input inputSetter = new Input();
    
    public PatientCreateNewView() {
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
        
        inputSetter.roundedField(registerName, Colors.borderInput, 12, "");
        inputSetter.roundedField(registerPhone, Colors.borderInput, 12, "");
        
        buttonSetter.solidButton(btnRegisterUser, Colors.mainColor, Colors.whiteColor, 14);
        buttonSetter.outlineButton(btnCancelCreateUser, Colors.redColor, Colors.redColor);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        selectPatientImage = new javax.swing.JLabel();
        selectPatientTitle = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        selectPatientLogo = new javax.swing.JLabel();
        patientName = new javax.swing.JLabel();
        registerName = new javax.swing.JTextField();
        patientName1 = new javax.swing.JLabel();
        registerPhone = new javax.swing.JFormattedTextField();
        btnRegisterUser = new javax.swing.JButton();
        btnCancelCreateUser = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        selectPatientTitle.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        selectPatientTitle.setText("Registrate");

        jLabel2.setText("Ingresa tus datos para comenzar");

        patientName.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        patientName.setForeground(new java.awt.Color(102, 102, 102));
        patientName.setText("Nombre(s)");

        patientName1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        patientName1.setForeground(new java.awt.Color(102, 102, 102));
        patientName1.setText("Teléfono");

        try {
            registerPhone.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.MaskFormatter("###-###-##-##")));
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
        }

        btnRegisterUser.setText("Registrarme");

        btnCancelCreateUser.setText("Cancelar");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(selectPatientTitle)
                            .addComponent(jLabel2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 357, Short.MAX_VALUE)
                        .addComponent(selectPatientLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(45, 45, 45))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(patientName)
                            .addComponent(registerName, javax.swing.GroupLayout.DEFAULT_SIZE, 569, Short.MAX_VALUE)
                            .addComponent(patientName1)
                            .addComponent(registerPhone)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(btnRegisterUser, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(btnCancelCreateUser, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(selectPatientImage, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(selectPatientImage, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(selectPatientTitle)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel2))
                    .addComponent(selectPatientLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(53, 53, 53)
                .addComponent(patientName)
                .addGap(18, 18, 18)
                .addComponent(registerName, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(patientName1)
                .addGap(18, 18, 18)
                .addComponent(registerPhone, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegisterUser, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancelCreateUser, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(231, Short.MAX_VALUE))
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
    public javax.swing.JButton btnCancelCreateUser;
    public javax.swing.JButton btnRegisterUser;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    public javax.swing.JLabel patientName;
    public javax.swing.JLabel patientName1;
    public javax.swing.JTextField registerName;
    public javax.swing.JFormattedTextField registerPhone;
    private javax.swing.JLabel selectPatientImage;
    private javax.swing.JLabel selectPatientLogo;
    private javax.swing.JLabel selectPatientTitle;
    // End of variables declaration//GEN-END:variables
}
