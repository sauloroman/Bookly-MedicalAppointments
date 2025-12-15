package entities;

import java.time.LocalDate;

public class Patient {
    
    private int id;
    private String name;
    private String phone;
    private LocalDate registerDate;
    private boolean activo;
    
    public Patient(){}

    public Patient(String name, String phone) {
        this.name = name;
        this.phone = phone;
        this.registerDate = LocalDate.now();
    }

    public Patient(
            int id, 
            String name, 
            String phone, 
            LocalDate registerDate, 
            boolean activo 
    ) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.registerDate = registerDate;
        this.activo = activo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public LocalDate getRegisterDate() {
        return registerDate;
    }

    public void setRegisterDate(LocalDate registerDate) {
        this.registerDate = registerDate;
    }

    public boolean getActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return id + " - " + name;
    }
}
