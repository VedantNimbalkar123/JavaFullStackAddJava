package tester;


import java.sql.SQLException;
import java.util.Scanner;

import dao.StudentDaoImpl;

public class UpdateStudentDetails {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		   try(Scanner sc=new Scanner(System.in)){
			  StudentDaoImpl s=new StudentDaoImpl();
			   System.out.println("enter Student set studentstd=? where studentid=?");
			  String msg =s.updateStudentDetails(sc.nextInt(),sc.next());
			  System.out.println(" Student record insertion status"+msg);
			  s.close();
			  
			   
		   } catch (SQLException s) {
			// TODO Auto-generated catch block
			s.printStackTrace();
		}
	   }

}
