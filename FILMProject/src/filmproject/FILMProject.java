package filmproject;

import filmproject.view.LoginForm;

public class FILMProject {

    public static void main(String[] args) {
        
        java.awt.EventQueue.invokeLater(() -> {
            LoginForm loginPage = new LoginForm();
            loginPage.setLocationRelativeTo(null); 
            loginPage.setVisible(true); 
        });
    }
}