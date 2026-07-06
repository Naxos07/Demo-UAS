package filmproject.dao;

import filmproject.config.DBConnection;
import filmproject.model.Account;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AccountDAOImpl implements AccountDAO {

    @Override
    public List<Account> ambilSemuaAccount() {
        List<Account> listAccount = new ArrayList<>();
        String query = "SELECT * FROM filmdb.account";

        // Menggunakan getKoneksi() karena getConnection() sebelumnya memicu tanda merah
        try (Connection conn = DBConnection.koneksiDB(); 
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Account acc = new Account();
                
                // PERBAIKAN 1: Menggunakan setID (D Kapital) sesuai Model Account Anda
                acc.setID(rs.getInt(1));           // Kolom 1: id
                acc.setUsername(rs.getString(2)); // Kolom 2: username
                acc.setPassword(rs.getString(3)); // Kolom 3: password
                
                // PERBAIKAN 2: Mengambil data role asli dari database (Bukan bypass tulisan manual lagi)
                acc.setRole(rs.getString(4));     // Kolom 4: role
                
                acc.setLastLogin(rs.getTimestamp(5)); // Kolom 5: last_login

                listAccount.add(acc);
            }

        } catch (SQLException e) {
            System.err.println("SQL Error di AccountDAOImpl [ambilSemuaAccount]: " + e.getMessage());
        }

        return listAccount;
    }

    @Override
    public Account login(String username, String password) {
        String query = "SELECT * FROM filmdb.account WHERE username = ? AND password = ?";
                     
        try (Connection conn = DBConnection.koneksiDB();
             PreparedStatement ps = conn.prepareStatement(query)) {
            
            ps.setString(1, username);
            ps.setString(2, password);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Account acc = new Account();
                    acc.setID(rs.getInt(1));
                    acc.setUsername(rs.getString(2));
                    acc.setPassword(rs.getString(3));
                    acc.setRole(rs.getString(4));
                    acc.setLastLogin(rs.getTimestamp(5));
                    return acc;
                }
            }
        } catch (SQLException e) {
            System.err.println("SQL Error di AccountDAOImpl [login]: " + e.getMessage());
        }
        return null;
    }
}