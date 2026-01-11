package dao;

import java.sql.SQLException;

public interface IBankAccountDao {
 
	String transferFunds(int srcId,int desId,double amt)throws SQLException;
	  
  
}  
