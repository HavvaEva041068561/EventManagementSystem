<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Create Event - Event Management System</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #f4f6f8;
            margin: 0;
            padding: 40px;
        }

        .container {
            width: 600px;
            margin: auto;
            background: white;
            padding: 30px;
            border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }

        h1 {
            text-align: center;
        }

        label {
            display: block;
            margin-top: 15px;
            margin-bottom: 5px;
            font-weight: bold;
        }

        input, textarea, select {
            width: 100%;
            padding: 10px;
            box-sizing: border-box;
        }

        textarea {
            height: 100px;
        }

        button {
            width: 100%;
            margin-top: 20px;
            padding: 12px;
            background-color: #333;
            color: white;
            border: none;
            cursor: pointer;
            font-size: 16px;
        }

        button:hover {
            background-color: #555;
        }

        .back-link {
            display: block;
            margin-top: 20px;
            text-align: center;
        }

        .error {
            color: red;
            margin-bottom: 15px;
        }
    </style>
</head>

<body>

<div class="container">

    <h1>Create Event</h1>

    <% if (request.getAttribute("errorMessage") != null) { %>
        <div class="error">
            <%= request.getAttribute("errorMessage") %>
        </div>
    <% } %>

    <form action="${pageContext.request.contextPath}/create-event"
          method="post">

        <label for="title">Event Title</label>
        <input type="text"
               id="title"
               name="title"
               required>

        <label for="description">Description</label>
        <textarea id="description"
                  name="description"
                  required></textarea>

        <label for="eventDateTime">Date and Time</label>
        <input type="datetime-local"
               id="eventDateTime"
               name="eventDateTime"
               required>

        <label for="location">Location</label>
        <input type="text"
               id="location"
               name="location"
               required>

        <label for="capacity">Capacity</label>
        <input type="number"
               id="capacity"
               name="capacity"
               min="1"
               required>

        <button type="submit">
            Create Event
        </button>

    </form>

    <a class="back-link"
       href="${pageContext.request.contextPath}/events">
        Back to Events
    </a>

</div>

</body>
</html>