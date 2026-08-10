package com.eventmanagement.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.eventmanagement.dao.RegistrationDAO;
import com.eventmanagement.model.Registration;
import com.eventmanagement.model.RegistrationStatus;
import com.eventmanagement.util.DBConnection;

public class RegistrationDAOImpl implements RegistrationDAO {

    @Override
    public boolean save(Registration registration) throws SQLException {

        String sql = """
                INSERT INTO registrations
                (
                    attendee_id,
                    event_id,
                    registration_date,
                    status
                )
                VALUES (?, ?, ?, ?)
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(
                    1,
                    registration.getAttendeeId()
            );

            statement.setInt(
                    2,
                    registration.getEventId()
            );

            statement.setTimestamp(
                    3,
                    Timestamp.valueOf(
                            registration.getRegistrationDate()
                    )
            );

            statement.setString(
                    4,
                    registration.getStatus().name()
            );

            return statement.executeUpdate() == 1;
        }
    }

    @Override
    public List<Registration> findByAttendeeId(int attendeeId)
            throws SQLException {

        List<Registration> registrations =
                new ArrayList<>();

        String sql = """
                SELECT registration_id,
                       attendee_id,
                       event_id,
                       registration_date,
                       status
                FROM registrations
                WHERE attendee_id = ?
                ORDER BY registration_date DESC
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, attendeeId);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                while (resultSet.next()) {
                    registrations.add(
                            mapRegistration(resultSet)
                    );
                }
            }
        }

        return registrations;
    }

    @Override
    public List<Registration> findByEventId(int eventId)
            throws SQLException {

        List<Registration> registrations =
                new ArrayList<>();

        String sql = """
                SELECT registration_id,
                       attendee_id,
                       event_id,
                       registration_date,
                       status
                FROM registrations
                WHERE event_id = ?
                ORDER BY registration_date DESC
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, eventId);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                while (resultSet.next()) {
                    registrations.add(
                            mapRegistration(resultSet)
                    );
                }
            }
        }

        return registrations;
    }

    @Override
    public boolean exists(int attendeeId, int eventId)
            throws SQLException {

        String sql = """
                SELECT COUNT(*)
                FROM registrations
                WHERE attendee_id = ?
                  AND event_id = ?
                  AND status = 'CONFIRMED'
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, attendeeId);
            statement.setInt(2, eventId);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                if (resultSet.next()) {
                    return resultSet.getInt(1) > 0;
                }
            }
        }

        return false;
    }

    @Override
    public int countConfirmedByEventId(int eventId)
            throws SQLException {

        String sql = """
                SELECT COUNT(*)
                FROM registrations
                WHERE event_id = ?
                  AND status = 'CONFIRMED'
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, eventId);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                if (resultSet.next()) {
                    return resultSet.getInt(1);
                }
            }
        }

        return 0;
    }

    @Override
    public boolean cancel(int registrationId)
            throws SQLException {

        String sql = """
                UPDATE registrations
                SET status = 'CANCELLED'
                WHERE registration_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, registrationId);

            return statement.executeUpdate() == 1;
        }
    }

    private Registration mapRegistration(
            ResultSet resultSet)
            throws SQLException {

        return new Registration(
                resultSet.getInt(
                        "registration_id"
                ),
                resultSet.getInt(
                        "attendee_id"
                ),
                resultSet.getInt(
                        "event_id"
                ),
                resultSet.getTimestamp(
                        "registration_date"
                ).toLocalDateTime(),
                RegistrationStatus.valueOf(
                        resultSet.getString(
                                "status"
                        )
                )
        );
    }
}