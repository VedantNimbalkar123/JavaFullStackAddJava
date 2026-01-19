package com.itp.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


public class ErrorServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 3664824927395264769L;

	protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter pw = res.getWriter();

        // include header
        RequestDispatcher rd1 = req.getRequestDispatcher("/header");
        rd1.include(req, res);

        // error message
        pw.println("<h1 style='color:red;text-align:center'>INVALID CREDENTIALS</h1>");

        // include footer
        RequestDispatcher rd2 = req.getRequestDispatcher("/footer");
        rd2.include(req, res);

        // DO NOT close writer
    }
}
