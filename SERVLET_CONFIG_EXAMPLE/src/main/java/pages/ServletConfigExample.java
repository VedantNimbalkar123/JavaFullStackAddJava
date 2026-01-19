package pages;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class ServletConfigExample extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	Connection con;
	
	@Override
	public void init(ServletConfig config) throws ServletException {
		super.init(config);
		//ServletConfig config=getServletConfig();

	    try {
	        // Read parameters from ServletConfig
	        String driver = config.getInitParameter("driver");
	        String url = config.getInitParameter("url");
	        String user = config.getInitParameter("username");
	        String pass = config.getInitParameter("password");

	        // Load driver
	        Class.forName(driver);

	        // Create connection
	        con = DriverManager.getConnection(url, user, pass);

	        System.out.println("MySQL Connected Successfully from init using ServletConfig");
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.setContentType("text/html");
		    PrintWriter out = response.getWriter();
		    ServletConfig config = getServletConfig();

		    // Read parameters from ServletConfig
		    String driver = config.getInitParameter("driver");
		    String url = config.getInitParameter("url");
		    String user = config.getInitParameter("username");
		    String pass = config.getInitParameter("password");

		    // Load driver
		    try {
		        Class.forName(driver);
		    } catch (ClassNotFoundException e) {
		        e.printStackTrace();
		    }

		    // Create connection
		    
		    try {
		    	con=DriverManager.getConnection(url,user,pass);
		    }catch(SQLException e) {
		    	e.printStackTrace();
		    }
		    
		    System.out.println("MYSQL Connected Successfullly from other than init using Servletconfig");
		  out.println("<h5> connection established </h5>");
	
	}
	

	
}
