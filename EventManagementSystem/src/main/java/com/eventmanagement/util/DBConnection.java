package com.eventmanagement.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {

    private static final String DATABASE_PATH =
            System.getProperty("user.home")
                    .replace("\\", "/")
                    + "/eventmanagementdb/events";

    private static final String URL =
            "jdbc:hsqldb:file:" + DATABASE_PATH
                    + ";shutdown=true";

    private static final String USER = "SA";
    private static final String PASSWORD = "";

    static {
        try {
            Class.forName("org.hsqldb.jdbc.JDBCDriver");
        } catch (ClassNotFoundException e) {
            throw new ExceptionInInitializerError(
                    "HSQLDB JDBC driver could not be loaded: "
                            + e.getMessage());
        }
    }

    private DBConnection() {
        // Utility class
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}