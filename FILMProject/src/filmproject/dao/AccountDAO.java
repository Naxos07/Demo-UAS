
package filmproject.dao;

import filmproject.model.Account;
import java.util.List;

public interface AccountDAO {
    List<Account> ambilSemuaAccount();
    Account login(String username, String password);
}