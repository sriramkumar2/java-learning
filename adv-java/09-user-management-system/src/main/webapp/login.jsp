
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Management System</title>
</head>

<body>

    <table width="100%">
        <tr>

            <!-- User Login Section -->
            <td align="left" width="50%">

                <h2>User Login</h2>

                <form action="UserServlet" method="post">

                    <input type="hidden" name="action" value="login">

                    <label>Email:</label>
                    <input type="email" name="email" required>

                    <br><br>

                    <label>Password:</label>
                    <input type="password" name="password" required>

                    <br><br>

                    <button type="submit">Login</button>

                </form>

                <%
                    String msg = (String) request.getAttribute("msg");

                    if (msg != null) {
                %>

                    <p><%= msg %></p>

                <%
                    }
                %>

                <a href="signup.jsp">New User? Sign Up</a>

            </td>

            <!-- Manage Users Section -->
            <td align="center" width="50%">

                <h3>Manage Users</h3>

                <a href="UserDisplayServlet">Display Users</a>

                <% if (session.getAttribute("loggedInEmail") != null) { %>
                    <p>Logged in as <%= session.getAttribute("loggedInEmail") %></p>
                    <a href="LogoutServlet">Logout</a>
                <% } else { %>
                    <p>(Login required)</p>
                <% } %>

            </td>

        </tr>
    </table>

</body>
</html>
