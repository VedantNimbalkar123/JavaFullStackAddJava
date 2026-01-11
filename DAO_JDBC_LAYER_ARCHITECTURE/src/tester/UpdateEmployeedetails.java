package tester;

import java.sql.SQLException;

import java.util.Scanner;

import dao.EmployeeDaoImpl;


public class UpdateEmployeedetails {
	 public static void main (String[] args) {
		   try(Scanner sc=new Scanner(System.in)){
			   EmployeeDaoImpl e=new EmployeeDaoImpl();
			   System.out.println("enter details empid,updated deptid,updated salary");
			  String msg=e.updateEmployeeDetails(sc.nextInt(),sc.next(),sc.nextDouble());
			  System.out.println("record updated staus"+msg);
			   e.close();
				   
			   
		   } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	   }
	}

