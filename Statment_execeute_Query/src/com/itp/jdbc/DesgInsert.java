package com.itp.jdbc;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class DesgInsert {

	    public static void main(String[] args) throws SQLException {

	        Scanner sc = new Scanner(System.in);

	        System.out.println("enter desg1");
	        String desg1 = sc.next();

	        System.out.println("enter desg2");
	        String desg2 = sc.next();

	        
	        desg1 = "'" + desg1 + "'";
	        desg2 = "'" + desg2 + "'";

	        Connection connection = DriverManager.getConnection(
	                "jdbc:mysql://localhost:3306/db1", "root", "Root");

	        if (connection != null) {
	            System.out.println("establish");
	        }

	        Statement st = connection.createStatement();
               
	        
	        String insertQuery="insert into  employee(id,name,sal,job)"+"values(105,'lala',8000.00,'manager')";
	        int insertRows = st.executeUpdate(insertQuery);
	        System.out.println(insertRows + " record inserted");
	        
	        String query = "select id,name,sal,job from employee "
	                     + "where job in(" + desg1 + "," + desg2 + ") "
	                     + "order by job";

	        System.out.println(query);

	        ResultSet rs = st.executeQuery(query);

	        while (rs.next()) {
	            System.out.println( rs.getInt(1) + " " +rs.getString(2) + " " +rs.getFloat(3) + " " +rs.getString(4));
	        }

	        sc.close();
	        connection.close();
	    }
	


}

