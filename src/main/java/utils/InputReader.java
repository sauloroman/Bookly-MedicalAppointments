package utils;

import javax.swing.JComboBox;

public class InputReader {
    
    public static String fromComboBox( JComboBox combo, String placeholder ) {
        String optionSelected = String.valueOf(combo.getSelectedItem());
        if ( optionSelected.equals(placeholder) ) return null;
        return optionSelected;
    }
    
}
