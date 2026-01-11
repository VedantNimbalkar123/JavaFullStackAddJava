package tester;

import java.sql.Date;
import java.sql.SQLException;

import java.util.Scanner;

import dao.EmployeeDaoImpl;
import pojo.Employee;

public class AddEmployeeDetailsTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   try(Scanner sc=new Scanner(System.in)){
			   EmployeeDaoImpl e=new EmployeeDaoImpl();
			   System.out.println("enter details name,address,salary,deptid,join_date(yyy-mm-dd)");
			   String msg=e.addEmployeeDetails(new Employee(0,sc.next(),sc.next(),sc.nextDouble(),sc.next(),Date.valueOf(sc.next())));
			  System.out.println("record insertion status"+msg);
			  e.close();
			  
			  
			   
		   } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	   }
	

	}


