package entities;

import java.time.LocalDateTime;

public class DoctorSession {
    
    private int idSesion;
    private int idDoctor;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;
    private boolean activo;

    public DoctorSession() {}

    public DoctorSession(int idDoctor, LocalDateTime fechaInicio, boolean activo) {
        this.idDoctor = idDoctor;
        this.fechaInicio = fechaInicio;
        this.activo = activo;
    }

    public DoctorSession(
            int idSesion,
            int idDoctor,
            LocalDateTime fechaInicio,
            LocalDateTime fechaFin,
            boolean activo
    ) {
        this.idSesion = idSesion;
        this.idDoctor = idDoctor;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.activo = activo;
    }

    public int getIdSesion() {
        return idSesion;
    }

    public void setIdSesion(int idSesion) {
        this.idSesion = idSesion;
    }

    public int getIdDoctor() {
        return idDoctor;
    }

    public void setIdDoctor(int idDoctor) {
        this.idDoctor = idDoctor;
    }

    public LocalDateTime getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(LocalDateTime fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public LocalDateTime getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(LocalDateTime fechaFin) {
        this.fechaFin = fechaFin;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
