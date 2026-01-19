package pages;


import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;



public class ServletContextDemo extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	     PrintWriter pw=response.getWriter();
	     response.setContentType("text/html");
	     //get servlet config obj
	     
	     ServletContext context= getServletContext();
	     String driver=context.getInitParameter("driver");
	     String url = context.getInitParameter("url");
	     String user = context.getInitParameter("username");
	     String pass = context.getInitParameter("password");

	     pw.println("<h2>ServletContext Example</h2>");
	     pw.println("Driver: " + driver + "<br>");
	     pw.println("DB URL: " + url + "<br>");
	     pw.println("DB User: " + user + "<br>");
	     pw.println("DB Pass: " + pass + "<br>");

	     try {
	         Class.forName(driver);
	         Connection con = DriverManager.getConnection(url, user, pass);
	         pw.println("<h3>Database Connected Successfully</h3>");
	     } catch (Exception e) {
	         pw.println("<h3>Error: " + e.getMessage() + "</h3>");
	     }


}
}