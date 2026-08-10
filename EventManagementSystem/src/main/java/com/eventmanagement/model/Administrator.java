package com.eventmanagement.model;

public class Administrator extends User {

    public Administrator() {
        super();
    }

    public Administrator(int userId, String firstName, String lastName,
                         String email, String passwordHash,
                         AccountStatus accountStatus) {

        super(userId, firstName, lastName, email, passwordHash, accountStatus);
    }
}