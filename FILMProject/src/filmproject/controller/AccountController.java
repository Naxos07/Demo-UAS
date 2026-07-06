package filmproject.controller;

import filmproject.dao.AccountDAOImpl;
import filmproject.model.Account;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class AccountController {
    private final AccountDAOImpl accountDAO = new AccountDAOImpl();
    
   
    public void tampilkanDataKeTabel(javax.swing.JTable tabelVisual) {
        if (tabelVisual == null) return;

        DefaultTableModel model = (DefaultTableModel) tabelVisual.getModel();
        model.setRowCount(0); 
        
        List<Account> listAccount = accountDAO.ambilSemuaAccount();
        
        for (Account acc : listAccount) {
            Object[] barisData = {
                acc.getUsername(),
                acc.getRole(),
                acc.getLastLoginAsString(),
                "[Reset Sandi] [Edit]" 
            };
            model.addRow(barisData);
        }
    }
}