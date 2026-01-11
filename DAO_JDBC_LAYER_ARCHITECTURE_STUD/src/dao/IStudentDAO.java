package dao;

import java.sql.SQLException;
import java.util.List;


import pojo.Student;

public interface IStudentDAO {
	//add a method declaration for getting student details

	List<Student> getStudentDetails(String studentstd, String beginDate, String endDate) throws SQLException;
    String addStudentDetails(Student s)throws SQLException;
    String updateStudentDetails(int studentid,String studentstd)throws SQLException;
    String deleteStudentDetails(int studentid)throws SQLException;
    
}
