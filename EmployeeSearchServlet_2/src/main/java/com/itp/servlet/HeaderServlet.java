package com.itp.servlet;

import jakarta.servlet.ServletException;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


public class HeaderServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	  protected void doGet(HttpServletRequest req, HttpServletResponse res)
	            throws ServletException, IOException {

		  PrintWriter out = res.getWriter();
		  out.println(
				    "<div style='display:flex; justify-content:center; margin:20px 0;'>" +
				        "<div style='background:red; color:white; padding:12px 30px; " +
				        "font-size:28px; font-weight:bold; border-radius:6px;'>" +
				            "Employee Details are" +
				        "</div>" +
				    "</div>"
				);

	    }
	}
