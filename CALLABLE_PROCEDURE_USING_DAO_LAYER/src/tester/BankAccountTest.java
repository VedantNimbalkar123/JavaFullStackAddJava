package tester;


import java.sql.SQLException;
import java.util.Scanner;

import dao.BankAccountDaoImpl;

public class BankAccountTest {
   public static void main(String[] args) {
	   try(Scanner sc=new Scanner(System.in)){
		   BankAccountDaoImpl i=new BankAccountDaoImpl();
		   System.out.println("enter details source acctno, desct accno, amt transfer");
		   String msg=i.transferFunds(sc.nextInt(), sc.nextInt(), sc.nextDouble());
		   System.out.println(msg);
		   i.close();
	   }
	   catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		   }
   }
}
