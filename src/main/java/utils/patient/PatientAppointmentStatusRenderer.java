package utils.patient;

import interfaces.AppointmentStatus;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.TableCellRenderer;

public class PatientAppointmentStatusRenderer extends JLabel implements TableCellRenderer {

    public PatientAppointmentStatusRenderer() {
        setOpaque(true);
        setHorizontalAlignment(CENTER);
        setFont(new Font("Segoe UI", Font.BOLD, 12));
        setBorder(new EmptyBorder(5, 10, 5, 10));
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable table,
            Object value,
            boolean isSelected,
            boolean hasFocus,
            int row,
            int column
    ) {
        if (value == null) return this;

        String status = value.toString();

        switch (AppointmentStatus.valueOf(status)) {
            case pendiente ->
                setBadge(new Color(255, 204, 0), new Color(120, 80, 0)); 
            case en_cola ->
                setBadge(new Color(90, 60, 150), Color.WHITE); 
            case atendiendo ->
                setBadge(new Color(0, 153, 255), Color.WHITE); 
            case atendida ->
                setBadge(new Color(46, 204, 113), Color.WHITE); 
            case cancelada ->
                setBadge(new Color(231, 76, 60), Color.WHITE); 
        }

        setText(status.replace("_", " ").toUpperCase());

        if (isSelected) {
            setBackground(table.getSelectionBackground());
        }

        return this;
    }

    private void setBadge(Color background, Color foreground) {
        setBackground(background);
        setForeground(foreground);
    }
}
