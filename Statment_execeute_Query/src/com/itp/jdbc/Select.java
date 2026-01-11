package com.itp.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Select {
   public static void main(String[] args) throws SQLException, ClassNotFoundException {
         Class.forName("com.mysql.cj.jdbc.Driver");
   Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/db1","root","Root");
  
		   if(connection!=null)
			   System.out.println("establish");
			   Statement st=connection.createStatement();
			   ResultSet rs= st.executeQuery("select * from employee");
		      while(rs.next())
		      {
		    	  System.out.println("details are "+"id is"+rs.getInt(1)+" "+" name is "+rs.getString(2)+" "+"sal is"+rs.getFloat(3));
		    	  
		      }
		      rs.close();
}
}

