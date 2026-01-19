package dao;

import java.sql.SQLException;
import java.util.List;

import pojos.Tutorial;

public interface ITutorialDao {
   List<String>getAllTopicsByName(String topicname)throws SQLException;
     Tutorial getTutorialDetails(String tutName) throws SQLException;
   String updateVisits(String tutName)throws SQLException;
}
