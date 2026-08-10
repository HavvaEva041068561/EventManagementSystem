package com.eventmanagement.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.eventmanagement.model.Attendee;
import com.eventmanagement.model.User;
import com.eventmanagement.service.RegistrationService;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final RegistrationService registrationService =
            new RegistrationService();

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("loggedInUser") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login"
            );

            return;
        }

        User user =
                (User) session.getAttribute("loggedInUser");

        if (!(user instanceof Attendee)) {

            response.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Only attendees can register for events."
            );

            return;
        }

        String eventIdText =
                request.getParameter("eventId");

        try {

            int eventId =
                    Integer.parseInt(eventIdText);

            boolean registered =
                    registrationService.register(
                            user.getUserId(),
                            eventId
                    );

            if (registered) {

                session.setAttribute(
                        "successMessage",
                        "Registration completed successfully."
                );

            } else {

                session.setAttribute(
                        "errorMessage",
                        "Registration could not be completed. "
                        + "The event may be full, cancelled, "
                        + "or you may already be registered."
                );
            }

            response.sendRedirect(
                    request.getContextPath() + "/events"
            );

        } catch (NumberFormatException e) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid event ID."
            );

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to register for event.",
                    e
            );
        }
    }
}