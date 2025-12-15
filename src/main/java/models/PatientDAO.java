package models;

import config.Database;
import interfaces.modelDAO;
import entities.Patient;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

// Data Access Object
public class PatientDAO implements modelDAO<Patient> {

    private final Database DATABASE;
    private PreparedStatement statement;
    private ResultSet result;
    private boolean response;

    public PatientDAO() {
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
    public ArrayList<Patient> getAll(int page, int limit) {
        ArrayList<Patient> patients = new ArrayList<>();

        try {
            int offset = (page - 1) * limit;

            statement = DATABASE.connect().prepareStatement(
                "SELECT * FROM paciente LIMIT ?, ?"
            );

            statement.setInt(1, offset);
            statement.setInt(2, limit);

            result = statement.executeQuery();

            while (result.next()) {

                LocalDate fecha = null;
                Date sqlDate = result.getDate("fecha_registro");
                if (sqlDate != null) fecha = sqlDate.toLocalDate();

                patients.add(new Patient(
                        result.getInt("id_paciente"),
                        result.getString("nombre"),
                        result.getString("telefono"),
                        fecha,
                        result.getBoolean("activo")
                ));
            }

        } catch (SQLException e) {
            System.out.println("No se pudieron obtener los pacientes: " + e.getMessage());
        } finally {
            dissconectResource();
        }

        return patients;
    }

    @Override
    public Patient getById(int id) {
        Patient patient = null;

        try {
            statement = DATABASE.connect().prepareStatement(
                "SELECT * FROM paciente WHERE id_paciente = ?"
            );

            statement.setInt(1, id);
            result = statement.executeQuery();

            if (result.next()) {

                LocalDate fecha = null;
                Date sqlDate = result.getDate("fecha_registro");
                if (sqlDate != null) fecha = sqlDate.toLocalDate();

                patient = new Patient(
                        result.getInt("id_paciente"),
                        result.getString("nombre"),
                        result.getString("telefono"),
                        fecha,
                        result.getBoolean("activo")
                );
            }

        } catch (SQLException e) {
            System.out.println("No se pudo obtener el paciente por id: " + e.getMessage());
        } finally {
            dissconectResource();
        }

        return patient;
    }

    @Override
    public boolean save(Patient data) {
        response = false;

        try {
            statement = DATABASE.connect().prepareStatement(
                "INSERT INTO paciente(nombre, telefono, fecha_registro, activo) VALUES (?, ?, ?, ?)"
            );

            statement.setString(1, data.getName());
            statement.setString(2, data.getPhone());
            statement.setDate(3, Date.valueOf(data.getRegisterDate()));
            statement.setBoolean(4, true);

            if (statement.executeUpdate() > 0) {
                response = true;
            }

        } catch (SQLException e) {
            System.out.println("No se pudo guardar el paciente: " + e.getMessage());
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
                "UPDATE paciente SET activo = ? WHERE id_paciente = ?"
            );

            statement.setBoolean(1, status);
            statement.setInt(2, id);

            if (statement.executeUpdate() > 0) {
                response = true;
            }

        } catch (SQLException e) {
            System.out.println("No se pudo cambiar el estado del paciente: " + e.getMessage());
        } finally {
            dissconectResource();
        }

        return response;
    }
    
    public boolean updatePatient(int userId, Patient patient) {
        response = false;
        try {
            
            String patientName = patient.getName();
            String patientPhone = patient.getPhone();
            
            statement = DATABASE.connect().prepareStatement(
                "UPDATE paciente SET nombre = ?, telefono = ? WHERE id_paciente = ?"
            );
            statement.setString(1, patientName);
            statement.setString(2, patientPhone);
            statement.setInt(3, userId);
            
            if ( statement.executeUpdate() > 0 ) {
                response = true;
            }
            
            statement.close();
            return response;
            
        } catch(SQLException e) {
            System.out.println("No se pudo actualizar el paciente: " + e.getMessage());
        } finally {
            dissconectResource();
        }
        return response;
    }
}
