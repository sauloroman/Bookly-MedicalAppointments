package models;

import config.Database;
import entities.DoctorSession;
import interfaces.modelDAO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.sql.Timestamp;
import java.util.ArrayList;

public class DoctorSessionDAO implements modelDAO<DoctorSession> {

    private final Database DATABASE;
    private PreparedStatement statement;
    private ResultSet result;
    private boolean response;

    public DoctorSessionDAO() {
        this.DATABASE = Database.getInstance();
    }

    private void dissconectResource() {
        try {
            if (result != null) result.close();
            if (statement != null) statement.close();
            DATABASE.disconnect();
        } catch (SQLException e) {
            System.out.println("Error al cerrar recursos: " + e.getMessage());
        }
    }

    @Override
    public DoctorSession getById(int id) {
        DoctorSession session = null;

        try {
            statement = DATABASE.connect().prepareStatement(
                "SELECT * FROM doctor_session WHERE id_sesion = ?"
            );
            statement.setInt(1, id);
            result = statement.executeQuery();

            if (result.next()) {
                session = new DoctorSession(
                        result.getInt("id_sesion"),
                        result.getInt("id_doctor"),
                        result.getTimestamp("fecha_inicio").toLocalDateTime(),
                        result.getTimestamp("fecha_fin") != null ? result.getTimestamp("fecha_fin").toLocalDateTime() : null,
                        result.getBoolean("activo")
                );
            }

            statement.close();
            result.close();

        } catch (SQLException e) {
            System.out.println("No se pudo obtener la sesión del doctor por id: " + e.getMessage());
        } finally {
            dissconectResource();
        }

        return session;
    }

    @Override
    public ArrayList<DoctorSession> getAll(int page, int limit) {
        ArrayList<DoctorSession> sessions = new ArrayList<>();

        try {
            statement = DATABASE.connect().prepareStatement(
                "SELECT * FROM doctor_session LIMIT ?, ?"
            );
            statement.setInt(1, page - 1);
            statement.setInt(2, limit);
            result = statement.executeQuery();

            while (result.next()) {
                sessions.add(new DoctorSession(
                        result.getInt("id_sesion"),
                        result.getInt("id_doctor"),
                        result.getTimestamp("fecha_inicio").toLocalDateTime(),
                        result.getTimestamp("fecha_fin") != null ? result.getTimestamp("fecha_fin").toLocalDateTime() : null,
                        result.getBoolean("activo")
                ));
            }

            statement.close();
            result.close();

        } catch (SQLException e) {
            System.out.println("No se pudieron obtener las sesiones: " + e.getMessage());
        } finally {
            dissconectResource();
        }

        return sessions;
    }

    @Override
    public boolean save(DoctorSession session) {
        response = false;

        try {
            statement = DATABASE.connect().prepareStatement(
                "INSERT INTO doctor_session (id_doctor, fecha_inicio, activo) VALUES (?, ?, ?)"
            );

            statement.setInt(1, session.getIdDoctor());
            statement.setTimestamp(2, Timestamp.valueOf(session.getFechaInicio()));
            statement.setBoolean(3, session.isActivo());

            if (statement.executeUpdate() > 0) {
                response = true;
            }

            statement.close();

        } catch (SQLException e) {
            System.out.println("No se pudo guardar la sesión del doctor: " + e.getMessage());
        } finally {
            dissconectResource();
        }

        return response;
    }

    @Override
    public boolean changeStatus(int id, boolean status) {
        response = false;

        try {
            statement = DATABASE.connect().prepareStatement(
                "UPDATE doctor_session SET activo = ?, fecha_fin = ? WHERE id_sesion = ?"
            );

            statement.setBoolean(1, status);
            statement.setTimestamp(2, status ? null : Timestamp.valueOf(LocalDateTime.now()));
            statement.setInt(3, id);

            if (statement.executeUpdate() > 0) {
                response = true;
            }

            statement.close();

        } catch (SQLException e) {
            System.out.println("No se pudo cambiar el estado de la sesión del doctor: " + e.getMessage());
        } finally {
            dissconectResource();
        }

        return response;
    }

    public DoctorSession getActiveSession() {
        DoctorSession session = null;

        try {
            statement = DATABASE.connect().prepareStatement(
                "SELECT * FROM doctor_session WHERE activo = TRUE LIMIT 1"
            );
            result = statement.executeQuery();

            if (result.next()) {
                session = new DoctorSession(
                        result.getInt("id_sesion"),
                        result.getInt("id_doctor"),
                        result.getTimestamp("fecha_inicio").toLocalDateTime(),
                        result.getTimestamp("fecha_fin") != null ? result.getTimestamp("fecha_fin").toLocalDateTime() : null,
                        true
                );
            }

            statement.close();
            result.close();

        } catch (SQLException e) {
            System.out.println("No se pudo obtener la sesión activa: " + e.getMessage());
        } finally {
            dissconectResource();
        }

        return session;
    }
}
