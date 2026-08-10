package com.eventmanagement.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.eventmanagement.dao.EventDAO;
import com.eventmanagement.model.Event;
import com.eventmanagement.model.EventStatus;
import com.eventmanagement.util.DBConnection;

public class EventDAOImpl implements EventDAO {

    @Override
    public List<Event> findAll() throws SQLException {

        List<Event> events = new ArrayList<>();

        String sql = """
                SELECT event_id,
                       title,
                       description,
                       event_date_time,
                       location,
                       capacity,
                       status,
                       organizer_id
                FROM events
                ORDER BY event_date_time
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet resultSet =
                     statement.executeQuery()) {

            while (resultSet.next()) {
                events.add(mapEvent(resultSet));
            }
        }

        return events;
    }

    @Override
    public Event findById(int eventId) throws SQLException {

        String sql = """
                SELECT event_id,
                       title,
                       description,
                       event_date_time,
                       location,
                       capacity,
                       status,
                       organizer_id
                FROM events
                WHERE event_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, eventId);

            try (ResultSet resultSet =
                         statement.executeQuery()) {

                if (resultSet.next()) {
                    return mapEvent(resultSet);
                }
            }
        }

        return null;
    }

    @Override
    public boolean save(Event event) throws SQLException {

        String sql = """
                INSERT INTO events
                (
                    title,
                    description,
                    event_date_time,
                    location,
                    capacity,
                    status,
                    organizer_id
                )
                VALUES (?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(
                             sql,
                             Statement.RETURN_GENERATED_KEYS
                     )) {

            statement.setString(
                    1,
                    event.getTitle()
            );

            statement.setString(
                    2,
                    event.getDescription()
            );

            statement.setTimestamp(
                    3,
                    Timestamp.valueOf(
                            event.getEventDateTime()
                    )
            );

            statement.setString(
                    4,
                    event.getLocation()
            );

            statement.setInt(
                    5,
                    event.getCapacity()
            );

            statement.setString(
                    6,
                    event.getStatus().name()
            );

            statement.setInt(
                    7,
                    event.getOrganizerId()
            );

            int rowsAffected =
                    statement.executeUpdate();

            if (rowsAffected != 1) {
                return false;
            }

            try (ResultSet generatedKeys =
                         statement.getGeneratedKeys()) {

                if (generatedKeys.next()) {
                    event.setEventId(
                            generatedKeys.getInt(1)
                    );
                }
            }

            return true;
        }
    }

    @Override
    public boolean update(Event event) throws SQLException {

        String sql = """
                UPDATE events
                SET title = ?,
                    description = ?,
                    event_date_time = ?,
                    location = ?,
                    capacity = ?,
                    status = ?,
                    organizer_id = ?
                WHERE event_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(
                    1,
                    event.getTitle()
            );

            statement.setString(
                    2,
                    event.getDescription()
            );

            statement.setTimestamp(
                    3,
                    Timestamp.valueOf(
                            event.getEventDateTime()
                    )
            );

            statement.setString(
                    4,
                    event.getLocation()
            );

            statement.setInt(
                    5,
                    event.getCapacity()
            );

            statement.setString(
                    6,
                    event.getStatus().name()
            );

            statement.setInt(
                    7,
                    event.getOrganizerId()
            );

            statement.setInt(
                    8,
                    event.getEventId()
            );

            return statement.executeUpdate() == 1;
        }
    }

    @Override
    public boolean cancel(int eventId)
            throws SQLException {

        String sql = """
                UPDATE events
                SET status = 'CANCELLED'
                WHERE event_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, eventId);

            return statement.executeUpdate() == 1;
        }
    }

    private Event mapEvent(ResultSet resultSet)
            throws SQLException {

        return new Event(
                resultSet.getInt("event_id"),
                resultSet.getString("title"),
                resultSet.getString("description"),
                resultSet
                        .getTimestamp("event_date_time")
                        .toLocalDateTime(),
                resultSet.getString("location"),
                resultSet.getInt("capacity"),
                EventStatus.valueOf(
                        resultSet.getString("status")
                ),
                resultSet.getInt("organizer_id")
        );
    }
}