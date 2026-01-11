package com.itp.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StatementTest {

	public static void main(String[] args) throws SQLException {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/db","root","root");
			Statement  statement=connection.createStatement();
			ResultSet rs=statement.executeQuery("select *from employee");
			
		}catch(ClassNotFoundException e){
			e.printStackTrace();
		}

	}

}
