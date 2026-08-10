package com.eventmanagement.model;

import java.time.LocalDateTime;

public class Event {

    private int eventId;
    private String title;
    private String description;
    private LocalDateTime eventDateTime;
    private String location;
    private int capacity;
    private EventStatus status;
    private int organizerId;

    public Event() {
    }

    public Event(int eventId, String title, String description,
                 LocalDateTime eventDateTime, String location,
                 int capacity, EventStatus status, int organizerId) {

        this.eventId = eventId;
        this.title = title;
        this.description = description;
        this.eventDateTime = eventDateTime;
        this.location = location;
        this.capacity = capacity;
        this.status = status;
        this.organizerId = organizerId;
    }

    public boolean isAvailable() {
        return status == EventStatus.ACTIVE && capacity > 0;
    }

    public void cancel() {
        this.status = EventStatus.CANCELLED;
    }

    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getEventDateTime() {
        return eventDateTime;
    }

    public void setEventDateTime(LocalDateTime eventDateTime) {
        this.eventDateTime = eventDateTime;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public EventStatus getStatus() {
        return status;
    }

    public void setStatus(EventStatus status) {
        this.status = status;
    }

    public int getOrganizerId() {
        return organizerId;
    }

    public void setOrganizerId(int organizerId) {
        this.organizerId = organizerId;
    }
}