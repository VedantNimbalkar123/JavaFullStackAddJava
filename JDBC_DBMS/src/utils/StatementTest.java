package utils;


import static utils.DBUtils.getConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import java.sql.ResultSet;



public class StatementTest {

	public static void main(String[] args) {
		try(Connection con=getConnection();	
				Statement st=con.createStatement();
				ResultSet rs=st.executeQuery("select * from my_emp");){
				
				
				while(rs.next())
					System.out.println("details "+rs.getInt(1)+rs.getString(2)+rs.getString(3)+
							rs.getDouble(4)+rs.getString(5)+rs.getDate(6));
				
				
			} catch (SQLException e) {
				
				e.printStackTrace();
			}

		}

	}


