
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Registration</title>
</head>
<body>

    <h2>User Registration</h2>

    <form action="UserServlet" method="post">

        <input type="hidden" name="action" value="register">

        <label>Name:</label>
        <input type="text" name="name" required>
        <br><br>

        <label>Email:</label>
        <input type="email" name="email" required>
        <br><br>

        <label>Phone:</label>
        <input type="text" name="phone" required>
        <br><br>

        <label>Gender:</label>
        <input type="text" name="gender" required>
        <br><br>

        <label>Password:</label>
        <input type="password" name="password" required>
        <br><br>

        <button type="submit">Register</button>

    </form>

  <%
    String msg = (String) request.getAttribute("msg");

    if (msg != null) {
%>
    <p><%= msg %></p>
<%
    }
%>

    <a href="login.jsp">Already have an account? Login</a>

</body>
</html>