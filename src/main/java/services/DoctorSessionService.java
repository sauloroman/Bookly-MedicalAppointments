package services;

import entities.DoctorSession;
import java.time.LocalDateTime;
import models.DoctorSessionDAO;

public class DoctorSessionService {
    
    private final DoctorSessionDAO doctorSessionDAO;

    public DoctorSessionService(DoctorSessionDAO doctorSessionDAO) {
        this.doctorSessionDAO = doctorSessionDAO;
    }

    public boolean startDoctorSession(int doctorId) {        
        DoctorSession active = doctorSessionDAO.getActiveSession();
        if (active != null) {
            doctorSessionDAO.changeStatus(active.getIdSesion(), false);
        }
        
        DoctorSession newSession = new DoctorSession(
                doctorId,
                LocalDateTime.now(),
                true
        );
        
        return doctorSessionDAO.save(newSession);
    }

    public boolean endActiveSession() {
        DoctorSession active = doctorSessionDAO.getActiveSession();
        
        if (active == null) {
            return false;
        }
        
        return doctorSessionDAO.changeStatus(active.getIdSesion(), false);
    }

    public DoctorSession getActiveSession() {
        return doctorSessionDAO.getActiveSession();
    }

    public boolean hasActiveDoctor() {
        return doctorSessionDAO.getActiveSession() != null;
    }

    public int getActiveDoctorId() {
        DoctorSession active = doctorSessionDAO.getActiveSession();
        return (active != null) ? active.getIdDoctor() : -1;
    }

    public void forceCloseAllActiveSessions() {
        DoctorSession active = doctorSessionDAO.getActiveSession();
        if (active != null) {
            doctorSessionDAO.changeStatus(active.getIdSesion(), false);
        }
    }
}
