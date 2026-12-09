package com.ashokit.controller;

import java.io.IOException;
import java.util.List;

import com.ashokit.dao.UserDAO;
import com.ashokit.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/UserServlet")
public class UserServlet extends HttpServlet {
	private UserDAO dao = new UserDAO();

	@Override
	protected void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException , IOException{
			
		String action = request.getParameter("action");
		
		if("register".equals(action)) {
			String name = request.getParameter("name");
			String email = request.getParameter("email");
			String phone = request.getParameter("phone");
			String gender = request.getParameter("gender");
			String password = request.getParameter("password");
			
			User user = new User();
			user.setName(name);
			user.setEmail(email);
			user.setPassword(password);
			user.setPhone(phone);
			user.setGender(gender);
			
			try {
				boolean result = dao.registerUser(user);
				
				if(result) {
					request.setAttribute("msg", "User Successgfully Registered");
				}
				else {
					request.setAttribute("msg", "Registration Failed");
				}
			}
			catch(Exception e) {
				request.setAttribute("msg",
				        "This email is already registered. Please use another email.");
			}
			
			request.getRequestDispatcher("signup.jsp").forward(request, response);
			
			
		}
		else if("login".equals(action)) {
			String email = request.getParameter("email");
			String password = request.getParameter("password");
			
			User user = new User();
			user.setEmail(email);
			user.setPassword(password);
			
			try {
				boolean status = dao.loginUser(user);
				
				if(status) {
					// Start a fresh session (prevents session fixation) and remember the logged-in user
					HttpSession old = request.getSession(false);
					if(old != null) {
						old.invalidate();
					}
					HttpSession session = request.getSession(true);
					session.setAttribute("loggedInEmail", user.getEmail());
					session.setAttribute("loggedInName", user.getName());
					request.setAttribute("msg", "User Successfully Logged in ");
				}
				else {
					request.setAttribute("msg", "Invalid Email or Password");
				}
			}
			catch(Exception e) {
				throw new ServletException(e);
			}
			request.getRequestDispatcher("login.jsp").forward(request,response);
			
		}
	}
}
