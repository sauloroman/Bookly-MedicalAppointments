package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Patron Singleton
public class Database {
    
    private final String DRIVER = "com.mysql.cj.jdbc.Driver";
    private final String URL = "jdbc:mysql://localhost:3306/";
    private final String DB = "citas";
    private final String USER = "root";
    private final String PASSWORD = "0112358Srsn..";
    
    public Connection connectionStr;
    public static Database instance;
    
    private Database() {
        this.connectionStr = null;
    }
    
    public synchronized static Database getInstance() {
        if ( instance == null ) {
            instance = new Database();
        } 
        return instance;
    }
    
    public Connection connect() {
        try {
            Class.forName(DRIVER);
            this.connectionStr = DriverManager.getConnection(URL + DB, USER, PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error en la conexion a la base de datos: " + e.getMessage());
        }
        
        return this.connectionStr;
    }
    
    public void disconnect() {
        try {
            this.connectionStr.close();
        } catch (SQLException e) {
            System.out.println("Error en la desconexion a la base de datos");
        }
    }
    
}
