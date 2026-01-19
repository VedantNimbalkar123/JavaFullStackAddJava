package com.itp.servlet;

import jakarta.servlet.ServletException;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class FooterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        PrintWriter out = res.getWriter();

        out.println("<hr>");
        out.println("<center>");
        out.println("<p>© 2026 Employee Portal</p>");
        out.println("<p>Developed by Vedant</p>");
        out.println("</center>");
        out.println("<hr>");
    }
}