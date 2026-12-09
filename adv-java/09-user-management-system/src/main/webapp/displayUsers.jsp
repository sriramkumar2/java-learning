
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.ashokit.model.User" %>
<%@ page import="java.util.List" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registered Users</title>
</head>

<body>

    <h2>Registered Users</h2>

    <%
        List<User> users = (List<User>) request.getAttribute("users");

        if (users != null && !users.isEmpty()) {
    %>

    <table border="1" cellpadding="10">

        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Phone</th>
            <th>Gender</th>
        </tr>

        <%
            for (User u : users) {
        %>

        <tr>
            <td><%= u.getId() %></td>
            <td><%= u.getName() %></td>
            <td><%= u.getEmail() %></td>
            <td><%= u.getPhone() %></td>
            <td><%= u.getGender() %></td>
        </tr>

        <%
            }
        %>

    </table>

    <%
        } else {
    %>

        <p>No users found.</p>

    <%
        }
    %>

    <br>

    <a href="login.jsp">Back to Login</a> | <a href="LogoutServlet">Logout</a>

</body>
</html>
