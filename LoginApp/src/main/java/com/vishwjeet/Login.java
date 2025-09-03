package com.vishwjeet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/Login")
public class Login extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String userName = request.getParameter("Uname");
		String pass = request.getParameter("pass");
		
		if(userName.equals("tutedude") && pass.equals("password")) {
		     HttpSession  session = request.getSession();
		     session.setAttribute("username", userName);
			response.sendRedirect("Welcome.jsp");
		}else {
			response.sendRedirect("login.jsp");
		}
	}


}
