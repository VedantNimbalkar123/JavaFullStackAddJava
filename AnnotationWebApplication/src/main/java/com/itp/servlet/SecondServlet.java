package com.itp.servlet;


import jakarta.servlet.ServletException;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;



public class SecondServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	public void init() throws ServletException {
		System.out.println("in init of SecondServlet ");
	}

	public void destroy() {
		
	}

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	  System.out.println("in doget() of SecondServlet");
		response.setContentType("text/html");
		PrintWriter pw=response.getWriter();
		pw.println("<h5>dateand time created by sECONDsERVLET "+LocalDateTime.now()+"</h5>");
		
	}

}
