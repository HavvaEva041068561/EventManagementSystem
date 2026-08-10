package com.eventmanagement.service;

import java.sql.SQLException;

import com.eventmanagement.dao.UserDAO;
import com.eventmanagement.dao.impl.UserDAOImpl;
import com.eventmanagement.model.User;

public class AuthenticationService {

    private final UserDAO userDAO;

    public AuthenticationService() {
        this.userDAO = new UserDAOImpl();
    }

    public AuthenticationService(UserDAO userDAO) {
        this.userDAO = userDAO;
    }

    public User login(String email, String password) throws SQLException {

        if (email == null || email.isBlank()) {
            return null;
        }

        if (password == null || password.isBlank()) {
            return null;
        }

        return userDAO.authenticate(email.trim(), password);
    }
}