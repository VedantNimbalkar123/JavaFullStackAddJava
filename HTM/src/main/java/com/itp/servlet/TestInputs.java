package com.itp.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;


@WebServlet("/test_input")
public class TestInputs extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		
		response.setContentType("text/html");
		
		try(PrintWriter pw=response.getWriter())
		{

            pw.print("<h5>Hello, " + request.getParameter("f1") + "</h5>");

            pw.print("<h5>Favorite Colors : "
                    + Arrays.toString(request.getParameterValues("clr"))
                    + "</h5>");

            pw.print("<h5>Chosen Browser : "
                    + request.getParameter("browser")
                    + "</h5>");

            pw.print("<h5>City : "
                    + request.getParameter("myselect")
                    + "</h5>");

            pw.print("<h5>Description : "
                    + request.getParameter("info")
                    + "</h5>");
		}
	}

	
	

	}


