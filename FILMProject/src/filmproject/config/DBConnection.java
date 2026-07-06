package filmproject.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    
    public static Connection koneksiDB() {
        
        String url = "jdbc:mysql://localhost:3306/filmdb"; 
        String dbUser = "root";
        String dbPass = "GabrielNaxos123"; 
        
        try {
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            
            return DriverManager.getConnection(url, dbUser, dbPass);
            
        } catch (ClassNotFoundException e) {
            System.err.println("Driver MySQL JDBC tidak ditemukan: " + e.getMessage());
            return null;
        } catch (SQLException e) {
            System.err.println("Koneksi Database Gagal: " + e.getMessage());
            return null;
        }
    }
}