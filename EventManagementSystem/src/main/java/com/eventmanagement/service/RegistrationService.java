package com.eventmanagement.service;

import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

import com.eventmanagement.dao.RegistrationDAO;
import com.eventmanagement.dao.impl.RegistrationDAOImpl;
import com.eventmanagement.model.Event;
import com.eventmanagement.model.Registration;
import com.eventmanagement.model.RegistrationStatus;

public class RegistrationService {

    private final RegistrationDAO registrationDAO;
    private final EventService eventService;

    public RegistrationService() {
        this.registrationDAO = new RegistrationDAOImpl();
        this.eventService = new EventService();
    }

    public RegistrationService(RegistrationDAO registrationDAO,
                               EventService eventService) {
        this.registrationDAO = registrationDAO;
        this.eventService = eventService;
    }

    public boolean register(int attendeeId, int eventId)
            throws SQLException {

        if (attendeeId <= 0 || eventId <= 0) {
            return false;
        }

        Event event = eventService.getEventById(eventId);

        if (event == null) {
            return false;
        }

        // Event must be active
        if (!event.isAvailable()) {
            return false;
        }

        // Prevent duplicate confirmed registration
        if (registrationDAO.exists(attendeeId, eventId)) {
            return false;
        }

        // Check actual confirmed registrations against capacity
        int confirmedRegistrations =
                registrationDAO.countConfirmedByEventId(eventId);

        if (confirmedRegistrations >= event.getCapacity()) {
            return false;
        }

        Registration registration = new Registration();

        registration.setAttendeeId(attendeeId);
        registration.setEventId(eventId);
        registration.setRegistrationDate(LocalDateTime.now());
        registration.setStatus(RegistrationStatus.CONFIRMED);

        return registrationDAO.save(registration);
    }

    public List<Registration> getAttendeeRegistrations(int attendeeId)
            throws SQLException {

        if (attendeeId <= 0) {
            throw new IllegalArgumentException(
                    "Attendee ID must be greater than zero."
            );
        }

        return registrationDAO.findByAttendeeId(attendeeId);
    }

    public List<Registration> getEventRegistrations(int eventId)
            throws SQLException {

        if (eventId <= 0) {
            throw new IllegalArgumentException(
                    "Event ID must be greater than zero."
            );
        }

        return registrationDAO.findByEventId(eventId);
    }

    public boolean cancelRegistration(int registrationId)
            throws SQLException {

        if (registrationId <= 0) {
            return false;
        }

        return registrationDAO.cancel(registrationId);
    }

    public int getConfirmedRegistrationCount(int eventId)
            throws SQLException {

        if (eventId <= 0) {
            return 0;
        }

        return registrationDAO.countConfirmedByEventId(eventId);
    }
}