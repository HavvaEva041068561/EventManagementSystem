package com.eventmanagement.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.eventmanagement.model.Organizer;
import com.eventmanagement.model.User;
import com.eventmanagement.service.EventService;

@WebServlet("/cancel-event")
public class CancelEventServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final EventService eventService = new EventService();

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

        if (!(user instanceof Organizer)) {

            response.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Only organizers can cancel events."
            );
            return;
        }

        String eventIdText =
                request.getParameter("eventId");

        try {

            int eventId =
                    Integer.parseInt(eventIdText);

            boolean cancelled =
                    eventService.cancelEvent(eventId);

            if (cancelled) {

                session.setAttribute(
                        "successMessage",
                        "Event cancelled successfully."
                );

            } else {

                session.setAttribute(
                        "errorMessage",
                        "Event could not be cancelled."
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
                    "Unable to cancel event.",
                    e
            );
        }
    }
}