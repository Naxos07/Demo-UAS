package filmproject.dao;

import filmproject.config.DBConnection;
import filmproject.model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAOImpl implements UserDAO {

    @Override
    public boolean validateLogin(User user) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        
        try (Connection conn = DBConnection.koneksiDB();
             PreparedStatement ps = conn != null ? conn.prepareStatement(sql) : null) {
            
            if (ps == null) return false;
            
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next(); 
            }
            
        } catch (SQLException e) {
            System.err.println("Gagal validasi login di database: " + e.getMessage());
            return false;
        }
    }
}