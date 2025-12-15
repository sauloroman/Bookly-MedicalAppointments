package utils.appointment;

import entities.Appointment;
import entities.Patient;
import interfaces.AppointmentStatus;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import services.PatientService;
import views.DoctorQueueView;
import views.PatientQueueView;

public class LoadInfoAppointmentTurn {
    
    private final PatientQueueView patientQueueView;
    private final DoctorQueueView doctorQueueView;
    private final PatientService patientService;
    
    public LoadInfoAppointmentTurn(
        PatientQueueView patientQueueView,
        DoctorQueueView doctorQueueView,
        PatientService patientService    
    ) {
        this.patientQueueView = patientQueueView;
        this.doctorQueueView = doctorQueueView;
        this.patientService = patientService;
    }
    
    public void inPatientQueueView(Appointment appointment) {
        patientQueueView.panelAppointment.removeAll();
        patientQueueView.panelAppointment.setLayout(new BorderLayout());
        patientQueueView.panelAppointment.setBackground(Color.WHITE);
        
        if (appointment == null) {
            JLabel noTurn = new JLabel("No tienes un turno asignado actualmente.");
            noTurn.setHorizontalAlignment(SwingConstants.CENTER);
            noTurn.setFont(new Font("Segoe UI", Font.PLAIN, 15));
            noTurn.setForeground(new Color(100, 100, 100));
            patientQueueView.panelAppointment.add(noTurn, BorderLayout.CENTER);
            patientQueueView.panelAppointment.revalidate();
            patientQueueView.panelAppointment.repaint();
            return;
        }

        JPanel card = buildAppointmentCard(appointment);
        patientQueueView.panelAppointment.add(card, BorderLayout.CENTER);

        patientQueueView.panelAppointment.revalidate();
        patientQueueView.panelAppointment.repaint();
    }
    
    public void inPatientQueueAttendingAppointmentView(Appointment appointment) {
        patientQueueView.panelAppointment.removeAll();
        patientQueueView.panelAppointment.setLayout(new BorderLayout());
        patientQueueView.panelAppointment.setBackground(Color.WHITE);
        if (appointment == null) {
            inPatientQueueView(null);
            return;
        }

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(20, 25, 20, 25));
        card.setBackground(new Color(210, 255, 230)); // verde claro

        JLabel title = new JLabel("¡Ya estás siendo atendido!");
        title.setFont(new Font("Segoe UI Semibold", Font.BOLD, 22));
        title.setForeground(new Color(0, 140, 90)); // verde intenso

        JLabel turn = new JLabel("Turno: " + appointment.getTurn());
        turn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        turn.setForeground(new Color(0, 120, 80)); // verde medio

        JLabel reason = new JLabel("Motivo: " + appointment.getReason());
        reason.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        reason.setForeground(new Color(60, 80, 70)); // gris verdoso suave

        JLabel hour = new JLabel("Creada a las: " + appointment.getCreationHour());
        hour.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        hour.setForeground(new Color(90, 110, 100)); // gris verdoso un poco más oscuro

        JLabel status = new JLabel("ATENDIENDO");
        status.setFont(new Font("Segoe UI", Font.BOLD, 14));
        status.setOpaque(true);
        status.setBackground(new Color(0, 160, 100)); // verde fuerte
        status.setForeground(Color.WHITE);
        status.setBorder(new EmptyBorder(6, 12, 6, 12));
        status.setAlignmentX(Component.LEFT_ALIGNMENT);

        card.add(title);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(turn);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(reason);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(hour);
        card.add(Box.createRigidArea(new Dimension(0, 15)));
        card.add(status);

        patientQueueView.panelAppointment.add(card, BorderLayout.CENTER);
        patientQueueView.panelAppointment.revalidate();
        patientQueueView.panelAppointment.repaint();
    }

    
    public void inDoctorQueueView(Appointment appointment) {
        buildDoctorAppointmentCard(appointment);
    }
    
    private void buildDoctorAppointmentCard(Appointment appointment) {
        if (appointment == null) {
            doctorQueueView.doctoAppointmentName.setText("Sin paciente en atención");
            doctorQueueView.doctoAppointmentName.setFont(new Font("Segoe UI", Font.PLAIN, 20));
            doctorQueueView.doctoAppointmentName.setForeground(new Color(120, 120, 120));

            doctorQueueView.doctoAppointmentPhone.setText("");
            doctorQueueView.doctoAppointmentReason.setText("");
            doctorQueueView.doctoAppointmentStatus.setText("");
            doctorQueueView.doctoAppointmentTurn.setText("");
            doctorQueueView.doctoAppointmentHour.setText("");
            return;
        }

        Patient patient = patientService.getById(appointment.getIdPatient());

        Color purple = new Color(102, 0, 204);
        Color darkText = new Color(50, 50, 50);
        Color grayText = new Color(100, 100, 100);

        doctorQueueView.doctoAppointmentTurn.setText("Turno: " + appointment.getTurn());
        doctorQueueView.doctoAppointmentTurn.setFont(new Font("Segoe UI Semibold", Font.BOLD, 26));
        doctorQueueView.doctoAppointmentTurn.setForeground(purple);

        doctorQueueView.doctoAppointmentName.setText("Paciente: " + patient.getName());
        doctorQueueView.doctoAppointmentName.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        doctorQueueView.doctoAppointmentName.setForeground(darkText);

        doctorQueueView.doctoAppointmentPhone.setText("Teléfono: " + patient.getPhone());
        doctorQueueView.doctoAppointmentPhone.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        doctorQueueView.doctoAppointmentPhone.setForeground(grayText);

        doctorQueueView.doctoAppointmentReason.setText("Motivo: " + appointment.getReason());
        doctorQueueView.doctoAppointmentReason.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        doctorQueueView.doctoAppointmentReason.setForeground(darkText);

        doctorQueueView.doctoAppointmentHour.setText("Creado a las: " + appointment.getCreationHour());
        doctorQueueView.doctoAppointmentHour.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        doctorQueueView.doctoAppointmentHour.setForeground(grayText);

        doctorQueueView.doctoAppointmentStatus.setText("• ATENDIENDO");
        doctorQueueView.doctoAppointmentStatus.setFont(new Font("Segoe UI", Font.BOLD, 14));
        doctorQueueView.doctoAppointmentStatus.setOpaque(true);
        doctorQueueView.doctoAppointmentStatus.setBackground(purple);
        doctorQueueView.doctoAppointmentStatus.setForeground(Color.WHITE);
        doctorQueueView.doctoAppointmentStatus.setBorder(new EmptyBorder(5, 12, 5, 12));
    }

    
    private JPanel buildAppointmentCard(Appointment appointment) {

        Patient patient = patientService.getById(appointment.getIdPatient());

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(15, 20, 15, 20));
        card.setBackground(new Color(245, 245, 255)); 
        card.setOpaque(true);

        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));
        
        JLabel turnLabel = new JLabel("Tu turno es: " + appointment.getTurn());
        turnLabel.setFont(new Font("Segoe UI Semibold", Font.BOLD, 20));
        turnLabel.setForeground(new Color(85, 0, 170));

        JLabel patientLabel = new JLabel("Paciente: " + (patient != null ? patient.getName() : "Desconocido"));
        patientLabel.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        patientLabel.setForeground(new Color(60, 60, 60));

        JLabel reasonLabel = new JLabel("Motivo: " + appointment.getReason());
        reasonLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        reasonLabel.setForeground(new Color(80, 80, 80));

        JLabel hourLabel = new JLabel("Hora creada: " + appointment.getCreationHour());
        hourLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        hourLabel.setForeground(new Color(120, 120, 120));
        
        JLabel statusLabel = new JLabel("Estado: " + formatStatus(appointment.getStatus()));
        statusLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        statusLabel.setOpaque(true);
        statusLabel.setBorder(new EmptyBorder(5, 10, 5, 10));
        statusLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        Color bgStatus = getStatusColor(appointment.getStatus());
        statusLabel.setBackground(bgStatus);
        statusLabel.setForeground(Color.WHITE);

        card.add(turnLabel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(patientLabel);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(reasonLabel);
        card.add(Box.createRigidArea(new Dimension(0, 5)));
        card.add(hourLabel);
        card.add(Box.createRigidArea(new Dimension(0, 10)));
        card.add(statusLabel);

        return card;
    }
    
    private String formatStatus(AppointmentStatus status) {
        return switch (status) {
            case en_cola -> "En cola";
            case pendiente -> "Pendiente";
            case atendiendo -> "Atendiendo";
            case atendida -> "Atendida";
            case cancelada -> "Cancelada";
            default -> status.toString();
        };
    }

    private Color getStatusColor(AppointmentStatus status) {
        return switch (status) {
            case en_cola -> new Color(76, 132, 255);
            case pendiente -> new Color(255, 193, 7);
            case atendiendo -> new Color(102, 0, 204);
            case atendida -> new Color(40, 167, 69);
            case cancelada -> new Color(220, 53, 69);
            default -> new Color(108, 117, 125);
        };
    }
}
