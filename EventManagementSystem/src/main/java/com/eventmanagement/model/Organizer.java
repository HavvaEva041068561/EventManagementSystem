package com.eventmanagement.model;

public class Organizer extends User {

    public Organizer() {
        super();
    }

    public Organizer(int userId, String firstName, String lastName,
                     String email, String passwordHash,
                     AccountStatus accountStatus) {

        super(userId, firstName, lastName, email, passwordHash, accountStatus);
    }
}