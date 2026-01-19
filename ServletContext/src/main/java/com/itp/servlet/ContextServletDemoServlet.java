package com.itp.servlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/contextDemo")
public class ContextServletDemoServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 response.setContentType("text/html");
	        PrintWriter out = response.getWriter();

	        // Get ServletContext object
	        ServletContext ctx = getServletContext();

	        // Read context parameters
	        String dbName = ctx.getInitParameter("dbName");
	        String dbUser = ctx.getInitParameter("dbUser");
	        String dbPass = ctx.getInitParameter("dbPass");

	        out.println("<h3>Database Details</h3>");
	        out.println("DB Name : " + dbName + "<br>");
	        out.println("DB User : " + dbUser + "<br>");
	        out.println("DB Pass : " + dbPass+"</br>");
	    }
	}



