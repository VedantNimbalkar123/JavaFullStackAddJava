package com.itp.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Delete {

	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		 Class.forName("com.mysql.cj.jdbc.Driver");
		   Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/db1","root","Root");
		  
		if(connection!=null)
			   System.out.println("establish");
			   Statement st=connection.createStatement();
			   int x= st.executeUpdate("delete from employee where id=101");
			   System.out.println(x);
			   if(x==1)
		      System.out.println("record deleted successfully");
			   else
				   System.out.println("record not deleted successfully");
		      
	}

}
