package controller;

import dao.UserDAO;
import model.User;

public class UserController {
    private final UserDAO userDao = new UserDAO();

    public User login(String email, String password) {
        
        if (email == null || email.isEmpty()) {
            return null; 
        }
        if (password == null || password.isEmpty()) {
            return null; 
        }
        
        if (!email.contains("@")) {
            return null; 
        }
        return userDao.login(email, password);
    }
}