package dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

import static utillity.UtilityTest.getConnection;
public class BankAccountDaoImpl implements IBankAccountDao {
  private Connection con;//state
  private CallableStatement cs;

  
   public BankAccountDaoImpl() throws SQLException{
	   con=getConnection();
	   //prepare sql query
	   String sql="{call transfer_funds(?,?,?,?,?)}";
	   cs=con.prepareCall(sql);
	   //register out params
	   cs.registerOutParameter(4, Types.DOUBLE);
	   cs.registerOutParameter(5, Types.DOUBLE);
	   
   }
  
  
   @Override
   public String transferFunds(int srcId, int desId, double amt) throws SQLException {
 	//set in params values
	cs.setInt(1, srcId);
 	cs.setInt(2, desId);
 	cs.setDouble(3,amt);
 	// executre stored procedure
 	cs.execute();
    StringBuilder sb=new StringBuilder("funds transfer");
    sb.append("updated src balance"+cs.getDouble(4));
    sb.append("updated dest balance"+cs.getDouble(5));
    return sb.toString();
   }
  
  
  public void close()throws SQLException{
	  if(cs!=null)
			cs.close();
		if(con!=null)
			con.close();
		System.out.println("BankAccount dao layer close");
  }
  
  
 
  
}
