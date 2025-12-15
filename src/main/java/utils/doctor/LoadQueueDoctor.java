package utils.doctor;

import entities.Appointment;
import interfaces.AppointmentStatus;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.util.Queue;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import services.PatientService;
import entities.Patient;

public class LoadQueueDoctor {
    
    private final PatientService patientService;
    
    public LoadQueueDoctor(PatientService patientService) {
        this.patientService = patientService;
    }
    
    public void load(Queue<Appointment> appointments, JPanel panel) {        
        panel.removeAll();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.WHITE);

        if (appointments == null || appointments.isEmpty()) {
            JLabel empty = new JLabel("No hay pacientes en la cola");
            empty.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            empty.setForeground(new Color(80, 80, 80));
            empty.setBorder(new EmptyBorder(10, 10, 10, 10));
            panel.add(empty);
            panel.revalidate();
            panel.repaint();
            return;
        }

        for (Appointment a : appointments) {
            JPanel card = createAppointmentCard(a);
            panel.add(card);
        }

        panel.revalidate();
        panel.repaint();
    }
    
    private JPanel createAppointmentCard(Appointment appointment) {

        boolean isBeingAttended = appointment.getStatus() == AppointmentStatus.atendiendo;

        JPanel wrapper = new JPanel(); 
        wrapper.setLayout(new BoxLayout(wrapper, BoxLayout.Y_AXIS));
        wrapper.setOpaque(false);
        wrapper.setBorder(new EmptyBorder(0, 0, 12, 0));   

        JPanel card = new JPanel();

        int height = isBeingAttended ? 110 : 80;
        card.setPreferredSize(new Dimension(350, height));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, height));

        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(15, 18, 15, 18)); 

        Color background;
        Color border;
        Color textColor = new Color(60, 60, 60);

        switch (appointment.getStatus()) {
            case en_cola -> {
                background = new Color(245, 245, 255);
                border = new Color(140, 90, 220);
            }
            case atendiendo -> {
                background = new Color(85, 0, 170);
                border = new Color(120, 20, 200);
                textColor = Color.WHITE;
            }
            case atendida -> {
                background = new Color(220, 255, 220);
                border = new Color(60, 160, 60);
            }
            case cancelada -> {
                background = new Color(255, 230, 230);
                border = new Color(200, 60, 60);
            }
            default -> {
                background = new Color(240, 240, 240);
                border = new Color(150, 150, 150);
            }
        }

        card.setBackground(background);
        card.setBorder(new LineBorder(border, isBeingAttended ? 3 : 1, true));

        JLabel lblTurn = new JLabel("Turno: " + appointment.getTurn());
        lblTurn.setFont(new Font("Segoe UI Semibold", 0, isBeingAttended ? 20 : 16));
        lblTurn.setForeground(isBeingAttended ? Color.WHITE : new Color(85, 0, 170));

        Patient patient = patientService.getById(appointment.getIdPatient());
        JLabel lblPatient = new JLabel("Paciente: " + patient.getName());
        lblPatient.setFont(new Font("Segoe UI", Font.PLAIN, isBeingAttended ? 16 : 13));
        lblPatient.setForeground(textColor);

        JLabel lblStatus = new JLabel("Estado: " + messageStatus(appointment.getStatus()));
        lblStatus.setFont(new Font("Segoe UI", Font.PLAIN, isBeingAttended ? 16 : 13));
        lblStatus.setForeground(textColor);

        JLabel lblHour = new JLabel("Hora: " + appointment.getCreationHour());
        lblHour.setFont(new Font("Segoe UI", Font.PLAIN, isBeingAttended ? 14 : 12));
        lblHour.setForeground(textColor);

        card.add(lblTurn);
        card.add(lblPatient);
        card.add(lblStatus);
        card.add(lblHour);

        wrapper.add(card);
        return wrapper;
    }
    
    private String messageStatus( AppointmentStatus status ) {
        switch (status) {
            case en_cola -> {
                return "EN ESPERA DE TURNO";
            }
            case atendiendo -> {
                return "ATENDIENDO";
            }
            default -> throw new AssertionError();
        }
    }

}





