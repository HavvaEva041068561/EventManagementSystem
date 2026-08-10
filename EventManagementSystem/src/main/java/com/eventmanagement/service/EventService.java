package com.eventmanagement.service;

import java.sql.SQLException;
import java.util.List;

import com.eventmanagement.dao.EventDAO;
import com.eventmanagement.dao.impl.EventDAOImpl;
import com.eventmanagement.model.Event;

public class EventService {

    private final EventDAO eventDAO;

    public EventService() {
        this.eventDAO = new EventDAOImpl();
    }

    public EventService(EventDAO eventDAO) {
        this.eventDAO = eventDAO;
    }

    public List<Event> getAllEvents() throws SQLException {
        return eventDAO.findAll();
    }

    public Event getEventById(int eventId) throws SQLException {
        return eventDAO.findById(eventId);
    }

    public boolean createEvent(Event event) throws SQLException {

        if (event == null) {
            return false;
        }

        if (event.getTitle() == null || event.getTitle().isBlank()) {
            return false;
        }

        if (event.getEventDateTime() == null) {
            return false;
        }

        if (event.getCapacity() <= 0) {
            return false;
        }

        return eventDAO.save(event);
    }

    public boolean updateEvent(Event event) throws SQLException {

        if (event == null || event.getEventId() <= 0) {
            return false;
        }

        if (event.getTitle() == null || event.getTitle().isBlank()) {
            return false;
        }

        if (event.getCapacity() <= 0) {
            return false;
        }

        return eventDAO.update(event);
    }

    public boolean cancelEvent(int eventId) throws SQLException {

        if (eventId <= 0) {
            return false;
        }

        return eventDAO.cancel(eventId);
    }
}