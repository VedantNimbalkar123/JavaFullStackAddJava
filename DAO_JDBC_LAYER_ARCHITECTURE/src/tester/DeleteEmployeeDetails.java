package tester;

import java.sql.SQLException;
import java.util.Scanner;

import dao.EmployeeDaoImpl;

public class DeleteEmployeeDetails {
	 public static void main (String[] args) {
		   try(Scanner sc=new Scanner(System.in)){
			   EmployeeDaoImpl e=new EmployeeDaoImpl();
			   System.out.println("enter empId");
			  String msg=e.deleteEmployeeDetails(sc.nextInt());
			  System.out.println("record deleted staus"+msg);
			   e.close();
				   
			   
		   } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	   }
	}

