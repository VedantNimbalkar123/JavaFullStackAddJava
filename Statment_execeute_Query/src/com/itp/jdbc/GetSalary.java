package com.itp.jdbc;

import java.sql.*;
import java.util.Scanner;

public class GetSalary {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
    	   Class.forName("com.mysql.cj.jdbc.Driver");
    	   Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/db1","root","Root");
    	  
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter start range of emp salary:");
        float startSal = sc.nextFloat();

        System.out.println("Enter end range of emp salary:");
        float endSal = sc.nextFloat();

        if (connection != null) 
        	 System.out.println("establish");

        Statement st = connection.createStatement();

        String query = "SELECT id, name, sal FROM employee WHERE sal >= "
                + startSal + " AND sal <= " + endSal;

        System.out.println(query);

        ResultSet rs = st.executeQuery(query);

        while (rs.next()) {
            System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getFloat(3));
        }
    }
}
