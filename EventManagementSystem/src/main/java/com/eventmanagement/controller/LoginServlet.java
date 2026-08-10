package com.eventmanagement.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.eventmanagement.model.User;
import com.eventmanagement.service.AuthenticationService;

public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final AuthenticationService authenticationService =
            new AuthenticationService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher dispatcher =
                request.getRequestDispatcher("/login.jsp");

        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        try {

            User user =
                    authenticationService.login(email, password);

            if (user != null) {

                HttpSession session = request.getSession();

                session.setAttribute("loggedInUser", user);

                response.sendRedirect(
                        request.getContextPath() + "/events"
                );

            } else {

                request.setAttribute(
                        "errorMessage",
                        "Invalid email, password, or inactive account."
                );

                RequestDispatcher dispatcher =
                        request.getRequestDispatcher("/login.jsp");

                dispatcher.forward(request, response);
            }

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to authenticate user.",
                    e
            );
        }
    }
}