package models;

import config.Database;
import interfaces.modelDAO;
import entities.Appointment;
import interfaces.AppointmentStatus;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.sql.Date;
import java.sql.Time;

public class AppointmentDAO implements modelDAO<Appointment>{

    private final Database DATABASE;
    private PreparedStatement statement;
    private ResultSet result;
    private boolean response;
    
    public AppointmentDAO() {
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
    public Appointment getById(int id) {
        Appointment appointment = null;
        try {
                
            statement = DATABASE.connect().prepareStatement("SELECT * FROM cita WHERE id = ?");
            statement.setInt(1, id);
            result = statement.executeQuery();
            
            if ( result.next() ) {
                appointment = new Appointment(
                    result.getInt("id_cita"),
                    result.getInt("id_paciente"),
                    result.getInt("id_doctor"),
                    String.valueOf(result.getDate("fecha")),
                    String.valueOf(result.getTime("hora_creacion")),
                    result.getInt("turno"),
                    result.getString("motivo"),
                    AppointmentStatus.valueOf(result.getString("estado")),
                    result.getBoolean("activo")
                );
            }
            statement.close();
            result.close();
        } catch( SQLException e ) {
            System.out.println("No se pudo obtener la cita por el id: " + e.getMessage());
        } finally {
            dissconectResource();
        }
        return appointment;
    }

    @Override
    public ArrayList<Appointment> getAll(int page, int limit) {
        ArrayList<Appointment> appointments = new ArrayList<>();
        try {
                
            statement = DATABASE.connect().prepareStatement(
                "SELECT * FROM cita LIMIT ?, ?"
            );
            statement.setInt(1, page);
            statement.setInt(2, limit);
            result = statement.executeQuery();
            
            while( result.next() ) {
                appointments.add(new Appointment(
                    result.getInt("id_cita"),
                    result.getInt("id_paciente"),
                    result.getInt("id_doctor"),
                    String.valueOf(result.getDate("fecha")),
                    String.valueOf(result.getTime("hora_creacion")),
                    result.getInt("turno"),
                    result.getString("motivo"),
                    AppointmentStatus.valueOf(result.getString("estado")),
                    result.getBoolean("activo")
                ));
            }
            
            statement.close();
            result.close();
        } catch(SQLException e) {
            System.out.println("No se pudo obtener las citas: " + e.getMessage());
        } finally {
            dissconectResource();
        }
        return appointments;
    }
    
    public ArrayList<Appointment> getAppointmentsOfUserByStatus( int patientId, AppointmentStatus status ) {
        ArrayList<Appointment> appointments = new ArrayList<>();
        try {

            statement = DATABASE.connect().prepareStatement(
                "SELECT * FROM cita WHERE id_cliente = ? AND estado = ? ORDER BY fecha DESC"
            );
            statement.setInt(1, patientId);
            statement.setString(2, String.valueOf(status));
            result = statement.executeQuery();
            
            while( result.next() ) {
                appointments.add(new Appointment(
                    result.getInt("id_cita"),
                    result.getInt("id_paciente"),
                    result.getInt("id_doctor"),
                    String.valueOf(result.getDate("fecha")),
                    String.valueOf(result.getTime("hora_creacion")),
                    result.getInt("turno"),
                    result.getString("motivo"),
                    AppointmentStatus.valueOf(result.getString("estado")),
                    result.getBoolean("activo")
                ));
            }
            
            statement.close();
            result.close();
        } catch( SQLException e ) {
            System.out.println("No se pudieron obtener las citas por estado");
        } finally {
            dissconectResource();
        }
        return appointments;
    }
    
    public ArrayList<Appointment> getQueueAppointmentsByDoctor(int doctorId) {
        ArrayList<Appointment> appointments = new ArrayList<>();
        try {

            statement = DATABASE.connect().prepareStatement(
                "SELECT * FROM cita " +
                "WHERE id_doctor = ? AND estado IN ('pendiente', 'en_cola', 'atendiendo') " +
                "ORDER BY turno ASC"
            );
            statement.setInt(1, doctorId);
            result = statement.executeQuery();

            while (result.next()) {
                appointments.add(new Appointment(
                    result.getInt("id_cita"),
                    result.getInt("id_paciente"),
                    result.getInt("id_doctor"),
                    String.valueOf(result.getDate("fecha")),
                    String.valueOf(result.getTime("hora_creacion")),
                    result.getInt("turno"),
                    result.getString("motivo"),
                    AppointmentStatus.valueOf(result.getString("estado")),
                    result.getBoolean("activo")
                ));
            }

            statement.close();
            result.close();

        } catch (SQLException e) {
            System.out.println("No se pudieron obtener las citas en cola del doctor: " + e.getMessage());
        } finally {
            dissconectResource();
        }
        return appointments;
    }
    
    public boolean updateAppointmentStatus( int id, AppointmentStatus status ) {
        response = false;
        try {
            
            statement = DATABASE.connect().prepareStatement(
                "UPDATE cita SET estado = ? WHERE id_cita = ?"
            );
            statement.setString(1, status.name());
            statement.setInt(2, id);
            
            if ( statement.executeUpdate() > 0 ) {
                response = true;
            }
            
            statement.close();
        } catch(SQLException e) {
            System.out.println("No se pudo actualizar el estado de la cita: " + e.getMessage());
        } finally {
            dissconectResource();
        }
        return response;
    }
    
    public ArrayList<Appointment> getPastAppointmentsOfUser( int userId ) {
        ArrayList<Appointment> appointments = new ArrayList<>();
        try {
            
            statement = DATABASE.connect().prepareStatement(
                "SELECT * FROM cita WHERE id_paciente = ? AND estado IN ('atendida', 'cancelada')"
            );
            statement.setInt(1, userId);
            result = statement.executeQuery();
            
            while ( result.next() ) {
                appointments.add(new Appointment(
                    result.getInt("id_cita"),
                    result.getInt("id_paciente"),
                    result.getInt("id_doctor"),
                    String.valueOf(result.getDate("fecha")),
                    String.valueOf(result.getTime("hora_creacion")),
                    result.getInt("turno"),
                    result.getString("motivo"),
                    AppointmentStatus.valueOf(result.getString("estado")),
                    result.getBoolean("activo")
                ));
            }
            
            statement.close();
            result.close();
        } catch(SQLException e){
            System.out.println("No se pudieron obtener la citas pasadas del usuario: " + e.getMessage());
        } finally {
            dissconectResource();
        }
        return appointments;
    }
    
    public ArrayList<Appointment> getPastAppointmetsOfDoctor( int doctorId ) {
        ArrayList<Appointment> appointments = new ArrayList<>();
        try {
            
            statement = DATABASE.connect().prepareStatement(
                "SELECT * FROM cita WHERE id_doctor = ? AND estado IN ('atendida', 'cancelada')"
            );
            statement.setInt(1, doctorId);
            result = statement.executeQuery();
            
            while ( result.next() ) {
                appointments.add(new Appointment(
                    result.getInt("id_cita"),
                    result.getInt("id_paciente"),
                    result.getInt("id_doctor"),
                    String.valueOf(result.getDate("fecha")),
                    String.valueOf(result.getTime("hora_creacion")),
                    result.getInt("turno"),
                    result.getString("motivo"),
                    AppointmentStatus.valueOf(result.getString("estado")),
                    result.getBoolean("activo")
                ));
            }
            
            statement.close();
            result.close();
        } catch(SQLException e){
            System.out.println("No se pudieron obtener la citas pasadas del doctor: " + e.getMessage());
        } finally {
            dissconectResource();
        }
        return appointments;
    } 
    
    public int getNextTurn(int doctorId) {
        int turn = 1;
        try {
            statement = DATABASE.connect().prepareStatement(
                "SELECT COALESCE(MAX(turno), 0) + 1 AS nextTurn FROM cita WHERE id_doctor = ?"
            );
            statement.setInt(1, doctorId);
            result = statement.executeQuery();

            if (result.next()) {
                turn = result.getInt("nextTurn");
            }

            statement.close();
            result.close();
        } catch (SQLException e) {
            System.out.println("No se pudo obtener el siguiente turno: " + e.getMessage());
        } finally {
            dissconectResource();
        }
        return turn;
    }
    
    @Override
    public boolean save(Appointment data) {
        response = false;
        try {
            
            int idDoctor = data.getIdDoctor();
            int idPatient = data.getIdPatient();
            String reason = data.getReason();
            Date date = Date.valueOf(data.getCreationDate());
            Time hour = Time.valueOf(data.getCreationHour());
            int turn = data.getTurn();
            String status = String.valueOf(data.getStatus());
            
            statement = DATABASE.connect().prepareStatement(
                "INSERT INTO cita (id_doctor, id_paciente, motivo, fecha, hora_creacion, turno, estado ) "
              + "VALUES (?, ?, ?, ?, ?, ?, ?)"      
            );
            statement.setInt(1, idDoctor);
            statement.setInt(2, idPatient);
            statement.setString(3, reason);
            statement.setDate(4, date);
            statement.setTime(5, hour);
            statement.setInt(6, turn);
            statement.setString(7, status);
            
            if ( statement.executeLargeUpdate() > 0 ) {
                response = true;
            }
            
            statement.close();
        } catch(SQLException e) {
            System.out.println("No se pudo guardar la cita: " + e.getMessage());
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
               "UPDATE cita SET activo = ? WHERE id = ?"
            );
            statement.setBoolean(1, status);
            statement.setInt(2, id);
            
            if ( statement.executeUpdate() > 0 ) {
                response = true;
            }
            
            statement.close();
        } catch(SQLException e) {
            System.out.println("No se pudo cambiar el estado de la cita: " + e.getMessage());
        } finally {
            dissconectResource();
        }
        return response;
    }
    
}
