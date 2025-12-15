package models;

import config.Database;
import entities.Doctor;
import interfaces.modelDAO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class DoctorDAO implements modelDAO<Doctor> {

    private final Database DATABASE;
    private PreparedStatement statement;
    private ResultSet result;
    private boolean response;
    
    public DoctorDAO() {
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
    public Doctor getById(int id) {
        Doctor doctor = null;
        try {
            
            statement = DATABASE.connect().prepareStatement(
                "SELECT * FROM doctor WHERE id_doctor = ?"
            );
            statement.setInt(1, id);
            result = statement.executeQuery();
            
            if ( result.next() ) {
                doctor = new Doctor(
                    result.getInt("id_doctor"),
                    result.getString("nombre"),
                    result.getString("especialidad"),
                    result.getString("telefono"),
                    result.getString("email"),
                    result.getBoolean("activo")
                );
            }
            
            statement.close();
            result.close();
        } catch(SQLException e) {
           System.out.println("No se pudo obtener el doctor por id: " + e.getMessage());
        } finally {
            dissconectResource();
        }
        return doctor;
    }

    @Override
    public ArrayList<Doctor> getAll(int page, int limit) {
        ArrayList<Doctor> doctors = new ArrayList<>();
        try {
            
            statement = DATABASE.connect().prepareStatement(
                "SELECT * FROM doctor LIMIT ?, ?"
            );
            statement.setInt(1, page - 1);
            statement.setInt(2, limit);
            result = statement.executeQuery();
            
            while( result.next() ) {
                doctors.add(new Doctor(
                    result.getInt("id_doctor"),
                    result.getString("nombre"),
                    result.getString("especialidad"),
                    result.getString("telefono"),
                    result.getString("email"),
                    result.getBoolean("activo")
                ));
            }
            
            statement.close();
            result.close();
        } catch(SQLException e) {
            System.out.println("No se pudo obtener los doctores: " + e.getMessage());
        } finally {
            dissconectResource();
        }
        return doctors;
    }
    
    @Override
    public boolean save(Doctor data) {
        response = false;
        try {
            
            String name = data.getName();
            String especialidad = data.getSpecialty();
            String telefono = data.getPhone();
            String email = data.getEmail();
            
            statement = DATABASE.connect().prepareStatement(
                "INSERT INTO doctor ( nombre, especialidad, telefono, email ) "
              + "VALUES (?, ?, ?, ?)"
            );
            statement.setString(1, name);
            statement.setString(2, especialidad);
            statement.setString(3, telefono);
            statement.setString(4, email);
            
            if ( statement.executeUpdate() > 0 ) {
                response = true;
            }
            
            statement.close();
            
        } catch( SQLException e ) {
            System.out.println("No se pudo guardar el doctor: " + e.getMessage());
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
                "UPDATE doctor SET activo = ? WHERE id = ?"
            );
            statement.setBoolean(1, status);
            statement.setInt(2, id);
            
            if ( statement.executeUpdate() > 0 ) {
                response = true;
            }
            statement.close();
        } catch(SQLException e) {
            System.out.println("No se pudo cambiar el estado del doctor: " + e.getMessage());
        } finally {
            dissconectResource();
        }
        return response;
    }
    
    public boolean updateDoctor(int doctorId, Doctor doctor ) {
        response = false;
        try {
            
            String newDoctorName = doctor.getName();
            String newDoctorSpecialty = doctor.getSpecialty();
            String newDoctorPhone = doctor.getPhone();
            String newDoctorEmail = doctor.getEmail();
            
            statement = DATABASE.connect().prepareStatement(
                "UPDATE doctor SET nombre = ?, especialidad = ?, telefono = ?, email = ? WHERE id_doctor = ?"
            );
            statement.setString(1, newDoctorName);
            statement.setString(2, newDoctorSpecialty);
            statement.setString(3, newDoctorPhone);
            statement.setString(4, newDoctorEmail);
            statement.setInt(5, doctorId);
            
            if ( statement.executeUpdate() > 0 ) {
                response = true;
            }
            statement.close();
            
        } catch(SQLException e) {
            System.out.println("No se pudo actualizar al doctor: " + e.getMessage());
        } finally {
            dissconectResource();
        }
        return response;
    }
}
