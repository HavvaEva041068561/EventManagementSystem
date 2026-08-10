package com.eventmanagement.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDateTime;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.eventmanagement.model.Event;
import com.eventmanagement.model.EventStatus;
import com.eventmanagement.model.Organizer;
import com.eventmanagement.model.User;
import com.eventmanagement.service.EventService;

@WebServlet("/create-event")
public class CreateEventServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final EventService eventService = new EventService();

    @Override
    protected void doGet(HttpServletRequest request,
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

        User user = (User) session.getAttribute("loggedInUser");

        if (!(user instanceof Organizer)) {

            response.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Only organizers can create events."
            );

            return;
        }

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/create-event.jsp");

        dispatcher.forward(request, response);
    }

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

        User user = (User) session.getAttribute("loggedInUser");

        if (!(user instanceof Organizer)) {

            response.sendError(
                    HttpServletResponse.SC_FORBIDDEN,
                    "Only organizers can create events."
            );

            return;
        }

        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String dateTime = request.getParameter("eventDateTime");
        String location = request.getParameter("location");
        String capacityText = request.getParameter("capacity");

        try {

            int capacity = Integer.parseInt(capacityText);

            LocalDateTime eventDateTime =
                    LocalDateTime.parse(dateTime);

            Event event = new Event();

            event.setTitle(title);
            event.setDescription(description);
            event.setEventDateTime(eventDateTime);
            event.setLocation(location);
            event.setCapacity(capacity);
            event.setStatus(EventStatus.ACTIVE);
            event.setOrganizerId(user.getUserId());

            boolean created =
                    eventService.createEvent(event);

            if (created) {

                response.sendRedirect(
                        request.getContextPath() + "/events"
                );

            } else {

                request.setAttribute(
                        "errorMessage",
                        "Event could not be created. Please check the information."
                );

                RequestDispatcher dispatcher =
                        request.getRequestDispatcher("/create-event.jsp");

                dispatcher.forward(request, response);
            }

        } catch (NumberFormatException e) {

            request.setAttribute(
                    "errorMessage",
                    "Capacity must be a valid number."
            );

            request.getRequestDispatcher("/create-event.jsp")
                   .forward(request, response);

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to create event.",
                    e
            );
        }
    }
}