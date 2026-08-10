package com.eventmanagement.dao;

import java.sql.SQLException;
import java.util.List;

import com.eventmanagement.model.Registration;

public interface RegistrationDAO {

    // Creates a new registration
    boolean save(Registration registration) throws SQLException;

    // Finds all registrations for one attendee
    List<Registration> findByAttendeeId(int attendeeId)
            throws SQLException;

    // Finds all registrations for one event
    List<Registration> findByEventId(int eventId)
            throws SQLException;

    // Checks whether an attendee already has
    // a confirmed registration for an event
    boolean exists(int attendeeId, int eventId)
            throws SQLException;

    // Counts confirmed registrations for an event
    int countConfirmedByEventId(int eventId)
            throws SQLException;

    // Cancels a registration by changing its status
    // to CANCELLED instead of deleting it
    boolean cancel(int registrationId)
            throws SQLException;
}