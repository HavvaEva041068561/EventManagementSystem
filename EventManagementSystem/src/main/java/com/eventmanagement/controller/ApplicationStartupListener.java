package com.eventmanagement.controller;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import com.eventmanagement.util.DatabaseInitializer;

public class ApplicationStartupListener
        implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent sce) {

        try {
            DatabaseInitializer.initialize();
            System.out.println(
                    "Event Management System database initialized."
            );

        } catch (Exception e) {
            throw new RuntimeException(
                    "Database initialization failed.",
                    e
            );
        }
    }
}