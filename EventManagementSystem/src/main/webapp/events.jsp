<%@ page language="java"
    contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.eventmanagement.model.Event" %>
<%@ page import="com.eventmanagement.model.User" %>
<%@ page import="com.eventmanagement.model.Organizer" %>
<%@ page import="com.eventmanagement.model.Attendee" %>

<%
    User loggedInUser =
        (User) request.getAttribute("loggedInUser");

    @SuppressWarnings("unchecked")
    List<Event> events =
        (List<Event>) request.getAttribute("events");

    String successMessage =
        (String) session.getAttribute("successMessage");

    String errorMessage =
        (String) session.getAttribute("errorMessage");
%>

<!DOCTYPE html>
<html>

<head>
<meta charset="UTF-8">

<title>Event Management System - Events</title>

<style>

    body {
        font-family: Arial, sans-serif;
        background-color: #f4f6f8;
        margin: 0;
        padding: 0;
    }

    .container {
        width: 90%;
        margin: 70px auto;
    }

    h1 {
        font-size: 48px;
        margin-bottom: 20px;
    }

    .welcome {
        font-size: 26px;
        margin-bottom: 35px;
    }

    .logout {
        margin-left: 20px;
        color: #333;
        font-size: 18px;
        font-weight: bold;
    }

    .button {
        display: inline-block;
        background-color: #333;
        color: white;
        padding: 18px 28px;
        text-decoration: none;
        font-size: 22px;
        margin-bottom: 40px;
    }

    .button:hover {
        background-color: #555;
    }

    .success {
        color: green;
        font-size: 24px;
        font-weight: bold;
        margin-bottom: 25px;
    }

    .error {
        color: red;
        font-size: 24px;
        font-weight: bold;
        margin-bottom: 25px;
    }

    table {
        width: 100%;
        border-collapse: collapse;
        background-color: white;
    }

    th {
        background-color: #333;
        color: white;
        padding: 20px;
        text-align: left;
        font-size: 22px;
    }

    td {
        border: 1px solid #ddd;
        padding: 20px;
        font-size: 20px;
        vertical-align: middle;
    }

    .cancelled {
        color: red;
        font-weight: bold;
    }

    input[type="submit"] {
        padding: 10px 20px;
        font-size: 18px;
        cursor: pointer;
    }

    .unavailable {
        font-size: 20px;
    }

</style>

</head>

<body>

<div class="container">

    <h1>Available Events</h1>

    <% if (successMessage != null) { %>

        <div class="success">
            <%= successMessage %>
        </div>

    <%
        session.removeAttribute("successMessage");
        }
    %>

    <% if (errorMessage != null) { %>

        <div class="error">
            <%= errorMessage %>
        </div>

    <%
        session.removeAttribute("errorMessage");
        }
    %>

    <% if (loggedInUser != null) { %>

        <div class="welcome">

            Welcome,
            <strong>
                <%= loggedInUser.getFullName() %>
            </strong>

            <a class="logout"
               href="<%= request.getContextPath() %>/logout">
                Logout
            </a>

        </div>

    <% } %>

    <!-- ORGANIZER ONLY -->

    <% if (loggedInUser instanceof Organizer) { %>

        <a class="button"
           href="<%= request.getContextPath() %>/create-event">
            Create Event
        </a>

    <% } %>

    <table>

        <thead>
            <tr>
                <th>ID</th>
                <th>Event</th>
                <th>Date</th>
                <th>Location</th>
                <th>Capacity</th>
                <th>Status</th>
                <th>Action</th>
            </tr>
        </thead>

        <tbody>

        <%
            if (events != null && !events.isEmpty()) {

                for (Event event : events) {
        %>

            <tr>

                <td>
                    <%= event.getEventId() %>
                </td>

                <td>

                    <strong>
                        <%= event.getTitle() %>
                    </strong>

                    <br>

                    <%= event.getDescription() == null
                            ? ""
                            : event.getDescription() %>

                </td>

                <td>
                    <%= event.getEventDateTime() %>
                </td>

                <td>
                    <%= event.getLocation() %>
                </td>

                <td>
                    <%= event.getCapacity() %>
                </td>

                <td>

                    <% if ("CANCELLED".equals(
                            event.getStatus().name())) { %>

                        <span class="cancelled">
                            CANCELLED
                        </span>

                    <% } else { %>

                        <%= event.getStatus() %>

                    <% } %>

                </td>

                <td>

                <% if ("CANCELLED".equals(
                        event.getStatus().name())) { %>

                    <span class="unavailable">
                        Unavailable
                    </span>

                <% } else if (loggedInUser instanceof Organizer) { %>

                    <form action="<%= request.getContextPath() %>/cancel-event"
                          method="post"
                          style="display:inline;">

                        <input type="hidden"
                               name="eventId"
                               value="<%= event.getEventId() %>">

                        <input type="submit"
                               value="Cancel">

                    </form>

                <% } else if (loggedInUser instanceof Attendee) { %>

                    <form action="<%= request.getContextPath() %>/register"
                          method="post"
                          style="display:inline;">

                        <input type="hidden"
                               name="eventId"
                               value="<%= event.getEventId() %>">

                        <input type="submit"
                               value="Register">

                    </form>

                <% } %>

                </td>

            </tr>

        <%
                }

            } else {
        %>

            <tr>
                <td colspan="7">
                    No events are currently available.
                </td>
            </tr>

        <%
            }
        %>

        </tbody>

    </table>

</div>

</body>

</html>