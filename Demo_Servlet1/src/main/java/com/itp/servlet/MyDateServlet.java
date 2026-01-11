package com.itp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

public class MyDateServlet extends GenericServlet {
 
	//public MyDateServlet()
	//{
	//	System.out.println(" 0 param constructor");
	//}
	@Override
	public void service(ServletRequest req, ServletResponse res ) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//get printWriter nstream by calling res.getWriter() by having
		PrintWriter pw=res.getWriter();
		//request processing and response generation logic
		Date d=new Date();//system date and time
		//System.out.println(d);
		pw.println("<h1> Date and time is :::" + d + "</h1>");
		pw.close();
		
	}

}
