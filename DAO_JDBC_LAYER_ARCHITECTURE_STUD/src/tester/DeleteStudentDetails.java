package tester;

import java.sql.SQLException;
import java.util.Scanner;

import dao.StudentDaoImpl;

public class DeleteStudentDetails {
	 public static void main (String[] args) {
		   try(Scanner sc=new Scanner(System.in)){
			   StudentDaoImpl s=new StudentDaoImpl();
			   System.out.println("enter studentId");
			  String msg=s.deleteStudentDetails(sc.nextInt());
			  System.out.println("record deleted staus"+msg);
			   s.close();
				   
			   
		   } catch (SQLException s) {
			// TODO Auto-generated catch block
			s.printStackTrace();
		}
	   }
}
