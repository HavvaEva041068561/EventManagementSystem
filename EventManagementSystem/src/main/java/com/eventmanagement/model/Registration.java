package com.eventmanagement.model;

import java.time.LocalDateTime;

public class Registration {

    private int registrationId;
    private int attendeeId;
    private int eventId;
    private LocalDateTime registrationDate;
    private RegistrationStatus status;

    public Registration() {
        this.registrationDate = LocalDateTime.now();
        this.status = RegistrationStatus.CONFIRMED;
    }

    public Registration(int registrationId, int attendeeId, int eventId,
                        LocalDateTime registrationDate,
                        RegistrationStatus status) {

        this.registrationId = registrationId;
        this.attendeeId = attendeeId;
        this.eventId = eventId;
        this.registrationDate = registrationDate;
        this.status = status;
    }

    public void confirm() {
        this.status = RegistrationStatus.CONFIRMED;
    }

    public void cancel() {
        this.status = RegistrationStatus.CANCELLED;
    }

    public int getRegistrationId() {
        return registrationId;
    }

    public void setRegistrationId(int registrationId) {
        this.registrationId = registrationId;
    }

    public int getAttendeeId() {
        return attendeeId;
    }

    public void setAttendeeId(int attendeeId) {
        this.attendeeId = attendeeId;
    }

    public int getEventId() {
        return eventId;
    }

    public void setEventId(int eventId) {
        this.eventId = eventId;
    }

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }

    public void setRegistrationDate(LocalDateTime registrationDate) {
        this.registrationDate = registrationDate;
    }

    public RegistrationStatus getStatus() {
        return status;
    }

    public void setStatus(RegistrationStatus status) {
        this.status = status;
    }
}