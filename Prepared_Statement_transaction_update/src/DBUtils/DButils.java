package DBUtils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DButils {
	private static Connection con;

	public static Connection getConnection() throws SQLException 
	{
			if(con==null)
			
			 con =  DriverManager.getConnection(
				    "jdbc:mysql://localhost:3306/db5", "root", "Root"
				);
		
		return con;
	}
	
}
