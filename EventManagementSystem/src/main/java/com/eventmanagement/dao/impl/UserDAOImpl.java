package com.eventmanagement.dao.impl;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.eventmanagement.dao.UserDAO;
import com.eventmanagement.model.AccountStatus;
import com.eventmanagement.model.Administrator;
import com.eventmanagement.model.Attendee;
import com.eventmanagement.model.Organizer;
import com.eventmanagement.model.User;
import com.eventmanagement.util.DBConnection;

public class UserDAOImpl implements UserDAO {

    @Override
    public User findByEmail(String email) throws SQLException {

        String sql = """
                SELECT user_id,
                       first_name,
                       last_name,
                       email,
                       password_hash,
                       role,
                       account_status
                FROM users
                WHERE email = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, email);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {
                    return mapUser(resultSet);
                }
            }
        }

        return null;
    }

    @Override
    public User authenticate(String email, String password)
            throws SQLException {

        User user = findByEmail(email);

        if (user == null) {
            return null;
        }

        if (!user.isActive()) {
            return null;
        }

        String enteredPasswordHash = hashPassword(password);

        if (enteredPasswordHash.equals(user.getPasswordHash())) {
            return user;
        }

        return null;
    }

    @Override
    public boolean save(User user) throws SQLException {

        String sql = """
                INSERT INTO users
                (
                    first_name,
                    last_name,
                    email,
                    password_hash,
                    role,
                    account_status
                )
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, user.getFirstName());
            statement.setString(2, user.getLastName());
            statement.setString(3, user.getEmail());
            statement.setString(4, user.getPasswordHash());
            statement.setString(5, determineRole(user));
            statement.setString(
                    6,
                    user.getAccountStatus().name()
            );

            return statement.executeUpdate() == 1;
        }
    }

    private User mapUser(ResultSet resultSet)
            throws SQLException {

        int userId = resultSet.getInt("user_id");
        String firstName = resultSet.getString("first_name");
        String lastName = resultSet.getString("last_name");
        String email = resultSet.getString("email");
        String passwordHash =
                resultSet.getString("password_hash");

        AccountStatus accountStatus =
                AccountStatus.valueOf(
                        resultSet.getString("account_status")
                );

        String role = resultSet.getString("role");

        switch (role) {

            case "ATTENDEE":
                return new Attendee(
                        userId,
                        firstName,
                        lastName,
                        email,
                        passwordHash,
                        accountStatus
                );

            case "ORGANIZER":
                return new Organizer(
                        userId,
                        firstName,
                        lastName,
                        email,
                        passwordHash,
                        accountStatus
                );

            case "ADMINISTRATOR":
                return new Administrator(
                        userId,
                        firstName,
                        lastName,
                        email,
                        passwordHash,
                        accountStatus
                );

            default:
                throw new SQLException(
                        "Unknown user role: " + role
                );
        }
    }

    private String determineRole(User user)
            throws SQLException {

        if (user instanceof Attendee) {
            return "ATTENDEE";
        }

        if (user instanceof Organizer) {
            return "ORGANIZER";
        }

        if (user instanceof Administrator) {
            return "ADMINISTRATOR";
        }

        throw new SQLException(
                "Unsupported user type: "
                        + user.getClass().getName()
        );
    }

    public static String hashPassword(String password) {

        try {

            MessageDigest digest =
                    MessageDigest.getInstance("SHA-256");

            byte[] encodedHash =
                    digest.digest(
                            password.getBytes(
                                    StandardCharsets.UTF_8
                            )
                    );

            StringBuilder hexString =
                    new StringBuilder();

            for (byte value : encodedHash) {

                String hex =
                        Integer.toHexString(
                                0xff & value
                        );

                if (hex.length() == 1) {
                    hexString.append('0');
                }

                hexString.append(hex);
            }

            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {

            throw new IllegalStateException(
                    "SHA-256 algorithm is unavailable.",
                    e
            );
        }
    }
}