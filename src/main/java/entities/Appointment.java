package entities;

import interfaces.AppointmentStatus;

public class Appointment {
    
    private int id;
    private int idPatient;
    private int idDoctor;
    private String creationDate;
    private String creationHour;
    private int turn;
    private String reason;
    private AppointmentStatus status; 
    private boolean activo;

    public Appointment() {}

    public Appointment(
            int idPatient, 
            int idDoctor, 
            String creationDate, 
            String creationHour, 
            int turn,
            String reason, 
            AppointmentStatus status
    ) {
        this.idPatient = idPatient;
        this.idDoctor = idDoctor;
        this.creationDate = creationDate;
        this.creationHour = creationHour;
        this.reason = reason;
        this.turn = turn;
        this.status = status;
    }

    public Appointment(
            int id, 
            int idPatient, 
            int idDoctor, 
            String creationDate, 
            String creationHour, 
            int turn,
            String reason, 
            AppointmentStatus status,
            boolean activo
    ) {
        this.id = id;
        this.idPatient = idPatient;
        this.idDoctor = idDoctor;
        this.creationDate = creationDate;
        this.creationHour = creationHour;
        this.turn = turn;
        this.reason = reason;
        this.status = status;
        this.activo = activo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdPatient() {
        return idPatient;
    }

    public void setIdPatient(int idPatient) {
        this.idPatient = idPatient;
    }

    public int getIdDoctor() {
        return idDoctor;
    }

    public void setIdDoctor(int idDoctor) {
        this.idDoctor = idDoctor;
    }

   
    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public String getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(String creationDate) {
        this.creationDate = creationDate;
    }

    public String getCreationHour() {
        return creationHour;
    }

    public void setCreationHour(String creationHour) {
        this.creationHour = creationHour;
    }

    public int getTurn() {
        return turn;
    }

    public void setTurn(int turn) {
        this.turn = turn;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
    
    
}
