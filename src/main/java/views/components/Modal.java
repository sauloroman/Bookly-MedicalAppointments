package views.components;

import java.awt.Color;
import java.awt.Font;
import javax.swing.JOptionPane;
import javax.swing.UIManager;

public class Modal {
    
    private final String titleWindow;
    
    public Modal(String titleWindow) {
        UIManager.put("OptionPane.background", "#222222");
        UIManager.put("Panel.background", new Color(245, 245, 245));
        UIManager.put("OptionPane.messageForeground", new Color(33, 33, 33));
        UIManager.put("OptionPane.messageFont", new Font("Sansserif", Font.PLAIN, 14));
        UIManager.put("OptionPane.yesButtonText", "Sí");
        UIManager.put("OptionPane.noButtonText", "No");
        UIManager.put("OptionPane.cancelButtonText", "Cancelar");
        this.titleWindow = titleWindow;
    }
    
    public void show( String message, String type ) {
        switch (type) {
            case "Success" -> JOptionPane.showMessageDialog(null, message, titleWindow, JOptionPane.INFORMATION_MESSAGE);
            case "Error" -> JOptionPane.showMessageDialog(null, message, titleWindow, JOptionPane.ERROR_MESSAGE);
            case "Warning" -> JOptionPane.showMessageDialog(null, message, titleWindow, JOptionPane.WARNING_MESSAGE);
        }
    }
    
    public int confirm (String messsage) {
        int answer = JOptionPane.showConfirmDialog(null, messsage, this.titleWindow, JOptionPane.YES_NO_OPTION);
        return answer;
    }
}
