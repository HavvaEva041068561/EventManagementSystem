package com.eventmanagement.model;

import java.util.ArrayList;
import java.util.List;

public class Attendee extends User {

    private List<Registration> registrations = new ArrayList<>();

    public Attendee() {
        super();
    }

    public Attendee(int userId, String firstName, String lastName,
                    String email, String passwordHash,
                    AccountStatus accountStatus) {

        super(userId, firstName, lastName, email, passwordHash, accountStatus);
    }

    public List<Registration> getRegistrations() {
        return registrations;
    }

    public void setRegistrations(List<Registration> registrations) {
        this.registrations = registrations;
    }

    public void addRegistration(Registration registration) {
        registrations.add(registration);
    }
}