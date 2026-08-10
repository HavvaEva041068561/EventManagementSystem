package com.eventmanagement.dao;

import java.sql.SQLException;

import com.eventmanagement.model.User;

public interface UserDAO {

    User findByEmail(String email) throws SQLException;

    User authenticate(String email, String password) throws SQLException;

    boolean save(User user) throws SQLException;
}