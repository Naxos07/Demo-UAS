package filmproject.controller;

import filmproject.dao.UserDAO;
import filmproject.dao.UserDAOImpl;
import filmproject.model.User;
import javax.swing.JOptionPane;

public class UserController {
    
    private final UserDAO userDAO = new UserDAOImpl();
    
    public void login(filmproject.view.LoginForm loginForm) {
        String username = loginForm.getTxtUsername().getText().trim();
        
        String password = loginForm.getTxtPassword().getText().trim();

        
        if (username.isEmpty() || password.isEmpty()) {
            showWarning(loginForm, "Username atau Password tidak boleh kosong!");
            return;
        }

        User user = new User(username, password);
        boolean isCredentialValid = userDAO.validateLogin(user);

        if (isCredentialValid) {
            showInfo(loginForm, "Login Berhasil! Selamat Datang " + username);
            loginForm.dispose();
            
            
            filmproject.view.DashboardForm dashboard = new filmproject.view.DashboardForm(username);
            dashboard.setLocationRelativeTo(null);
            dashboard.setVisible(true);
            
        } else {
            showError(loginForm, "Username atau Password Salah!");
        }
    }

    
    private void showWarning(filmproject.view.LoginForm loginForm, String pesan) {
        JOptionPane.showMessageDialog(loginForm, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    private void showInfo(filmproject.view.LoginForm loginForm, String pesan) {
        JOptionPane.showMessageDialog(loginForm, pesan, "Sukses", JOptionPane.INFORMATION_MESSAGE);
    }

    private void showError(filmproject.view.LoginForm loginForm, String pesan) {
        JOptionPane.showMessageDialog(loginForm, pesan, "Login Gagal", JOptionPane.ERROR_MESSAGE);
    }
}