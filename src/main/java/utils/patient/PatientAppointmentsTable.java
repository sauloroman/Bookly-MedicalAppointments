package utils.patient;

import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import entities.Appointment;
import javax.swing.JLabel;
import services.DoctorService;
import services.PatientService;

public class PatientAppointmentsTable {
    
    public static DefaultTableModel create(ArrayList<Appointment> appointments, DoctorService doctorService) {
        String[] columns = {"Id", "Doctor", "Fecha de creación", "Hora", "Motivo", "Estado"};
        DefaultTableModel table = new DefaultTableModel(null, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 1) return JLabel.class;
                return Object.class;
            }
        };
        
        String[] row = new String[6];
        for( Appointment app: appointments ) {
           row[0] = String.valueOf(app.getId());
           row[1] = doctorService.getDoctorById(app.getIdDoctor()).getName();
           row[2] = app.getCreationDate();
           row[3] = app.getCreationHour();
           row[4] = app.getReason();
           row[5] = String.valueOf(app.getStatus());
           table.addRow(row);
        }
        
        return table;
    }
    
    public static DefaultTableModel createForDoctor(ArrayList<Appointment> appointments, PatientService patientService) {
        String[] columns = {"Id", "Paciente", "Fecha de creación", "Hora", "Motivo", "Estado"};
        DefaultTableModel table = new DefaultTableModel(null, columns) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 1) return JLabel.class;
                return Object.class;
            }
        };
        
        String[] row = new String[6];
        for( Appointment app: appointments ) {
           row[0] = String.valueOf(app.getId());
           row[1] = patientService.getById(app.getIdPatient()).getName();
           row[2] = app.getCreationDate();
           row[3] = app.getCreationHour();
           row[4] = app.getReason();
           row[5] = String.valueOf(app.getStatus());
           table.addRow(row);
        }
        
        return table;
    }    
}
