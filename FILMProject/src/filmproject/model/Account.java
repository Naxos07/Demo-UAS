package filmproject.model;

import java.sql.Timestamp;

public class Account {
    // TAMBAHAN: Menambahkan atribut id agar sinkron dengan kolom database Anda
    private int id; 
    private String username;
    private String password;
    private String role;
    private Timestamp lastLogin; 

    
    public Account() {
    }

    
    public Account(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

     
    public Account(String username, String role, Timestamp lastLogin) {
        this.username = username;
        this.role = role;
        this.lastLogin = lastLogin;
    }

    
    public int getID() {
        return id;
    }

    public void setID(int id) {
        this.id = id;
    }
    // ========================================================

    
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public Timestamp getLastLogin() { return lastLogin; }
    public void setLastLogin(Timestamp lastLogin) { this.lastLogin = lastLogin; }
    
    
    public String getLastLoginAsString() {
        return (lastLogin != null) ? lastLogin.toString() : "-";
    }
}