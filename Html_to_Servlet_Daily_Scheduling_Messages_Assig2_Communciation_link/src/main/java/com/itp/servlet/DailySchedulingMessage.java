package com.itp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class DailySchedulingMessage extends HttpServlet {

	@Override
	public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		
		PrintWriter pw=res.getWriter();
		res.setContentType("text/html");
		LocalDateTime ldt=LocalDateTime.now();

		 int hour=ldt.getHour(); //gives current hour of the day 0 to 23
		    pw.println("<h1 style='color:red;text-align:center'>"+ldt.toString()+"</h1>");
		    if(hour<9)
		        pw.println("<h1 style='color:orange;text-align:center'>Workout Time </h1>");
		    else if(hour<18)
		        pw.println("<h1 style='color:green;text-align:center'>Office Hours </h1>");
		    else if(hour<22)
		        pw.println("<h1 style='color:pink;text-align:center'>Family Time </h1>");
		    else
		        pw.println("<h1 style='color:red;text-align:center'>Sleeping Time </h1>");

		    //add home hyperlink
		    pw.println("<br> <a href='http://localhost:8082/Html_to_Servlet_Daily_Scheduling_Messages_Assig2_Communciation_link/page.html'>home</a>");
		}
}

