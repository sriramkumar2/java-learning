package com.ashokit.controller;

import java.io.IOException;
import java.util.List;

import com.ashokit.dao.UserDAO;
import com.ashokit.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/UserDisplayServlet")
public class UserDisplayServlet extends HttpServlet {
	private UserDAO dao = new UserDAO();
	
	@Override
	protected void doGet(HttpServletRequest request , HttpServletResponse response) throws ServletException,IOException
	{
		// Only logged-in users may view the user list
		HttpSession session = request.getSession(false);
		if(session == null || session.getAttribute("loggedInEmail") == null) {
			request.setAttribute("msg", "Please log in to view registered users.");
			request.getRequestDispatcher("login.jsp").forward(request, response);
			return;
		}

		try {
		List<User> users = dao.displayUsers();
		
		request.setAttribute("users", users);
		
		RequestDispatcher rd = request.getRequestDispatcher("displayUsers.jsp");
		rd.forward(request, response);
		
		}
		catch(Exception e) {
			throw new ServletException(e);
		}
	}
}
