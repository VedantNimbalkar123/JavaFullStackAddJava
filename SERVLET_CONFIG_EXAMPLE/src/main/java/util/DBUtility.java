package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBUtility {

	 private static String url;
	    private static String user;
	    private static String password;

	    // Called once during server startup
	    public static void initMethod(String driver, String dbUrl, String dbUser, String dbPass)
	            throws ClassNotFoundException {

	        Class.forName(driver);   // Load driver once
	        url = dbUrl;
	        user = dbUser;
	        password = dbPass;
	    }

	    // Called by DAO whenever connection is needed
	    public static Connection getConnection() throws SQLException {
	        return DriverManager.getConnection(url, user, password);
	    }
	}
