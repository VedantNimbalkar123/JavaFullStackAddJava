package utils;

import java.util.Scanner;
import static utils.DBUtils.getConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
public class PerparedStatementTest1 {
	private static final String sql =
		    "select empid, name, salary, join_date " +
		    "from my_emp where deptid=? and join_date between ? and ?";

	public static void main(String[] args) {
     try(Scanner sc=new Scanner(System.in);
    		 Connection con=getConnection();
    		 PreparedStatement pst=con.prepareStatement(sql);
    		 
    		 
  
    		 ) {	
    	  System.out.println("Enter dept id:");
    	 pst.setString(1, sc.next());
    	 System.out.println("Enter start date (yyyy-mm-dd):");
    	 pst.setDate(2, Date.valueOf(sc.next()));
    	 System.out.println("Enter end date (yyyy-mm-dd):");
    	 pst.setDate(3,Date.valueOf(sc.next()));
    	 try(ResultSet rs=pst.executeQuery();){
    		 while (rs.next()) {
    			 System.out.println(
    				        "EmpID: " + rs.getInt(1) +
    				        ", Name: " + rs.getString(2) +
    				        ", Salary: " + rs.getDouble(3) +
    				        ", Join Date: " + rs.getDate(4)
    				    );
    	 }
     }
 
	} catch (SQLException e) {
		
		e.printStackTrace();
	}
	}
	

}



