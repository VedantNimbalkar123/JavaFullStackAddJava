package dao;

import static utility.DBUtility.getConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import pojos.Tutorial;


public class TutorialDaoImpl implements ITutorialDao {

	
	private Connection con;
	private PreparedStatement pst1,pst2,pst3;
	
	
	public TutorialDaoImpl() throws ClassNotFoundException, SQLException
	{
		con=getConnection();
    	pst1=con.prepareStatement("select t1.name from tutorials t1 inner join topics t2 on topic_id=id where t2.name=? ");
    	//pst2.get all details based on tutorial names
    	pst2=con.prepareStatement("select *from tutorials where name=?");
    	//pst3:update visits based  on tutorial name
    	pst3=con.prepareStatement("update tutorials set visits=visits+1 where name=?");
   
    	System.out.println("TutorialDao Created");
		
	}
	
	@Override
	public List<String> getAllTopicsByName(String topicname) throws SQLException {
		
		List<String> tutNames=new ArrayList<>();
		pst1.setString(1, topicname);
		try(ResultSet rs=pst1.executeQuery()){
			while(rs.next()) {
				tutNames.add(rs.getString(1));
			}
		}
		return tutNames;
	}

	@Override
	public Tutorial getTutorialDetails(String tutName) throws SQLException {
	//set in param:tut name
		pst2.setString(1, tutName);
		try(ResultSet rst=pst2.executeQuery()){
			if(rst.next()) {
				return new Tutorial(
					    rst.getInt(1),
					    tutName,              // ✅ Java-wise correct
					    rst.getString(3),
					    rst.getDate(4),
					    rst.getInt(5),
					    rst.getString(6),
					    rst.getInt(7)
					);

			}
			
		}
		return null;
		
	}

	@Override
	public String updateVisits(String tutName) throws SQLException {
		pst3.setString(1, tutName);
		int updateCount=pst3.executeUpdate();
		if(updateCount==1)
			return "Visits updated";
		
		return "Visits updation failed..";
	}

	

}
