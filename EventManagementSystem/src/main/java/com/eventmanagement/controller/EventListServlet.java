package com.eventmanagement.controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.eventmanagement.model.Event;
import com.eventmanagement.model.User;
import com.eventmanagement.service.EventService;

@WebServlet("/events")
public class EventListServlet extends HttpServlet {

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

        try {

            List<Event> events = eventService.getAllEvents();

            request.setAttribute("events", events);

            User loggedInUser =
                    (User) session.getAttribute("loggedInUser");

            request.setAttribute("loggedInUser", loggedInUser);

            RequestDispatcher dispatcher =
                    request.getRequestDispatcher("/events.jsp");

            dispatcher.forward(request, response);

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to load events.",
                    e
            );
        }
    }
}