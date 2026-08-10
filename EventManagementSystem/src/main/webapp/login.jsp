<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Event Management System - Login</title>

<style>
    body {
        font-family: Arial, sans-serif;
        background-color: #f4f6f8;
        margin: 0;
        padding: 0;
    }

    .container {
        width: 380px;
        margin: 100px auto;
        background-color: white;
        padding: 30px;
        border-radius: 8px;
        box-shadow: 0 0 10px rgba(0,0,0,0.1);
    }

    h2 {
        text-align: center;
        margin-bottom: 25px;
    }

    label {
        display: block;
        margin-top: 15px;
    }

    input[type="email"],
    input[type="password"] {
        width: 100%;
        padding: 10px;
        margin-top: 5px;
        box-sizing: border-box;
    }

    input[type="submit"] {
        width: 100%;
        margin-top: 20px;
        padding: 10px;
        background-color: #333;
        color: white;
        border: none;
        cursor: pointer;
    }

    input[type="submit"]:hover {
        background-color: #555;
    }

    .error {
        color: red;
        margin-top: 15px;
        text-align: center;
    }
</style>

</head>

<body>

<div class="container">

    <h2>Event Management System</h2>

    <form action="${pageContext.request.contextPath}/login"
          method="post">

        <label for="email">Email</label>

        <input type="email"
               id="email"
               name="email"
               required>

        <label for="password">Password</label>

        <input type="password"
               id="password"
               name="password"
               required>

        <input type="submit"
               value="Login">

    </form>

    <% if (request.getAttribute("errorMessage") != null) { %>

        <div class="error">
            <%= request.getAttribute("errorMessage") %>
        </div>

    <% } %>

</div>

</body>
</html>