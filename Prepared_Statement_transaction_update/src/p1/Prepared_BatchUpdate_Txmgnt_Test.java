package p1;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
import static DBUtils.DButils.getConnection;
public class Prepared_BatchUpdate_Txmgnt_Test {

	static Connection con=null;
	public static void main(String[] args)   {
		
		String sql1="update account set balance=balance- ? where acc_no=?";
		String sql2="update account set balance=balance+ ? where acc_no=?";
		try {
			con=getConnection();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		try(Scanner sc=new Scanner(System.in);
		 PreparedStatement pst1=con.prepareStatement(sql1);
		PreparedStatement pst2=con.prepareStatement(sql2);		
							
		){
			con.setAutoCommit(false); // disabled auto commut mde
			System.out.println("enter amount to be withdraw");
			double amt=sc.nextDouble();
			pst1.setDouble(1, amt);
			System.out.println("enter account no from where we want to withdraw");
			pst1.setInt(2, sc.nextInt());
			pst1.addBatch();
			
			pst2.setDouble(1, amt);
			System.out.println("enter account no from where we want to deposit");
			pst2.setInt(2, sc.nextInt());
			pst2.addBatch();
			
			int result[]=pst1.executeBatch();
			for(int i=0;i<result.length  ;i++)
			{
				System.out.println(result[i]);
				if(result[i]==1)
					System.out.println(" withdraw succesful");
				else {
				System.out.println(" withdraw unsuccesful");
				con.rollback();
				}
		
			}
			int result1[]=pst2.executeBatch();
			
			
			for(int i=0;i<result1.length  ;i++)
			{
				System.out.println(result[i]);
				if(result1[i]==1 && result[i]==1 )
				{
					System.out.println("deposit succesful");
					con.commit();
				}
				else
				{
				System.out.println(" deposit unsuccesful");	
				con.rollback();
				}
		
			}
			for(int i=0;i<result.length && i<result1.length ;i++) {
			if(result[i]==0 || result1[i]==0)
			System.out.println("whole transaction failed");
			}
			
			
	}
	catch(SQLException e)
	{
		System.out.println("txnt unsuccesful");
		e.printStackTrace();
		try {
			con.rollback();
		} catch (SQLException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		
	}

	}
}

