package com.eventmanagement.dao;

import java.sql.SQLException;
import java.util.List;

import com.eventmanagement.model.Event;

public interface EventDAO {

    // Returns all events
    List<Event> findAll() throws SQLException;

    // Finds one event by ID
    Event findById(int eventId) throws SQLException;

    // Creates a new event
    boolean save(Event event) throws SQLException;

    // Updates an existing event
    boolean update(Event event) throws SQLException;

    // Changes the event status to CANCELLED
    boolean cancel(int eventId) throws SQLException;
}