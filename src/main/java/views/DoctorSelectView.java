package views;

import constants.Colors;
import java.awt.Color;
import javax.swing.WindowConstants;
import views.components.Button;
import views.components.ImageCustom;
import views.components.Input;

public class DoctorSelectView extends javax.swing.JFrame {

    private final Button buttonSetter = new Button();
    private final ImageCustom imageSetter = new ImageCustom();
    private final Input inputSetter = new Input();
    
    public DoctorSelectView() {
        initComponents();
        init();
    }
    
    private void init() {
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setResizable(false);
        setSize(1100, 650);
        setLocationRelativeTo(null);
        
        selectDoctorTitle.setForeground(Color.decode(Colors.mainColor));
        
        imageSetter.addImage(selectDoctorImage, "/images/select-doctor.png", selectDoctorImage.getHeight());
        imageSetter.addImage(selectDoctorLogo, "/images/logo.png", selectDoctorLogo.getWidth());
        
        inputSetter.roundedComboBox(doctorsCombo, Colors.whiteColor, Colors.textColor, Colors.borderInput, 12);
        
        buttonSetter.solidButton(selectDoctorBtnLogin, Colors.mainColor, Colors.whiteColor, 14);
        buttonSetter.outlineButton(btnCancel, Colors.redColor, Colors.redColor);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        selectDoctorImage = new javax.swing.JLabel();
        selectDoctorTitle = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        doctorsCombo = new javax.swing.JComboBox<>();
        selectDoctorBtnLogin = new javax.swing.JButton();
        selectDoctorLogo = new javax.swing.JLabel();
        btnCancel = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        selectDoctorTitle.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        selectDoctorTitle.setText("Selecciona Doctor");

        jLabel2.setText("Selecciona el doctor con el cual quieres manejar la atención de las citas");

        selectDoctorBtnLogin.setText("Seleccionar Doctor");

        btnCancel.setText("Cancelar");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(53, 53, 53)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(selectDoctorTitle)
                    .addComponent(jLabel2)
                    .addComponent(doctorsCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 522, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(selectDoctorLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(selectDoctorBtnLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32)
                        .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 125, Short.MAX_VALUE)
                .addComponent(selectDoctorImage, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(selectDoctorLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(50, 50, 50)
                .addComponent(selectDoctorTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addGap(45, 45, 45)
                .addComponent(doctorsCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(selectDoctorBtnLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(selectDoctorImage, javax.swing.GroupLayout.DEFAULT_SIZE, 650, Short.MAX_VALUE)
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
    public javax.swing.JButton btnCancel;
    private javax.swing.ButtonGroup buttonGroup1;
    public javax.swing.JComboBox<String> doctorsCombo;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    public javax.swing.JButton selectDoctorBtnLogin;
    private javax.swing.JLabel selectDoctorImage;
    private javax.swing.JLabel selectDoctorLogo;
    private javax.swing.JLabel selectDoctorTitle;
    // End of variables declaration//GEN-END:variables
}
