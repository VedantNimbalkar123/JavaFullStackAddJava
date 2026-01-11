package utils;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;
import static utils.DBUtils.getConnection;


public class TestProcedure1 {
	
public static void main(String[] args) throws SQLException{
	String sql="{call pinsert(?,?)}";
	try(Scanner sc=new Scanner(System.in);
			Connection con=getConnection(); ){
				CallableStatement cst=con.prepareCall(sql);
				System.out.println("enter subjetid");
				cst.setInt(1,sc.nextInt());
				System.out.println("enter subjetname");
				cst.setString(2,sc.next());
				
				boolean flag=cst.execute();
				System.out.println("falg is"+flag);
	}
}


}
