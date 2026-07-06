package filmproject.dao;

import filmproject.model.User;

public interface UserDAO {
    boolean validateLogin(User user);
}