package views;

import constants.Colors;
import java.awt.Color;
import views.components.Button;
import views.components.ImageCustom;
import views.components.Input;

public class MainFrameView extends javax.swing.JFrame {

    private final Button buttonSetter = new Button();
    private final ImageCustom imageSetter = new ImageCustom();
    private final Input inputSetter = new Input();
    
    public MainFrameView() {
        initComponents();
        init();
    }
    
    private void init() {
        setResizable(false);
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setVisible(true);
        
        loginTitle.setForeground(Color.decode(Colors.mainColor));
        
        imageSetter.addImage(loginImage, "/images/login.png", loginImage.getHeight());
        imageSetter.addImage(loginLogo, "/images/logo.png", loginLogo.getWidth());
        
        inputSetter.roundedComboBox(loginTypeRole, Colors.whiteColor, Colors.textColor, Colors.borderInput, 12);
        
        buttonSetter.solidButton(loginBtnLogin, Colors.mainColor, Colors.whiteColor, 14);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        loginImage = new javax.swing.JLabel();
        loginTitle = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        loginTypeRole = new javax.swing.JComboBox<>();
        loginBtnLogin = new javax.swing.JButton();
        loginLogo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        loginTitle.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        loginTitle.setText("Iniciar Sesión");

        jLabel2.setText("Selecciona un rol para el inicio de la aplicación");

        loginTypeRole.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Selecciona un rol", "Doctor", "Paciente" }));

        loginBtnLogin.setText("Iniciar Sesión");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(loginImage, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 102, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(loginTitle)
                        .addComponent(jLabel2)
                        .addComponent(loginTypeRole, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(loginBtnLogin, javax.swing.GroupLayout.DEFAULT_SIZE, 522, Short.MAX_VALUE))
                    .addComponent(loginLogo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(76, 76, 76))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(loginImage, javax.swing.GroupLayout.DEFAULT_SIZE, 650, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(48, 48, 48)
                .addComponent(loginLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addComponent(loginTitle)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addGap(45, 45, 45)
                .addComponent(loginTypeRole, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(loginBtnLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    public javax.swing.JButton loginBtnLogin;
    private javax.swing.JLabel loginImage;
    private javax.swing.JLabel loginLogo;
    private javax.swing.JLabel loginTitle;
    public javax.swing.JComboBox<String> loginTypeRole;
    // End of variables declaration//GEN-END:variables
}
