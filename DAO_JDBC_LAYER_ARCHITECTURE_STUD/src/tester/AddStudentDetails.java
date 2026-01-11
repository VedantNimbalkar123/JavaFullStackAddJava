package tester;

import java.sql.Date;
import java.sql.SQLException;
import java.util.Scanner;

import dao.StudentDaoImpl;
import pojo.Student;

public class AddStudentDetails {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   try(Scanner sc=new Scanner(System.in)){
			  StudentDaoImpl s=new StudentDaoImpl();
			  System.out.println("Enter details in this order:");
			   System.out.println("name address addmissiondate(yyy-mm-dd) studentstd)");
			 String msg =s.addStudentDetails(new Student(0,sc.next(), sc.next(), Date.valueOf(sc.next()) ,sc.next()));
			  System.out.println(" Student record insertion status"+msg);
			  s.close();
			  
			  
			   
		   } catch (SQLException s) {
			// TODO Auto-generated catch block
			s.printStackTrace();
		}
	   }
	
}
