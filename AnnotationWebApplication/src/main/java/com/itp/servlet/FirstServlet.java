package com.itp.servlet;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
//key value pair
//key:First
//value:com.itp.servlet.FirstServlet
import java.time.LocalDateTime;
@WebServlet(urlPatterns={"/First","/Third"},loadOnStartup=10)
public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;


	public void init() throws ServletException {
		System.out.println("in init() firstintiazed");
	}


	public void destroy() {
			}

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("in doget() of FirstServlet");
		response.setContentType("text/html");
		PrintWriter pw=response.getWriter();
		pw.println("<h5>date and time created by fIRSTsERVLET "+LocalDateTime.now()+"</h5>");
		
		
	}

}
