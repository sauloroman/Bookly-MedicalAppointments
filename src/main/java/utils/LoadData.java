package utils;

import java.util.ArrayList;
import javax.swing.JComboBox;

public class LoadData {
    
    public static <T> void loadComboBox(JComboBox comboBox, ArrayList<T> items) {
        comboBox.removeAllItems();
        
        for (T item : items) {
            comboBox.addItem(item);
        }
    }
}
