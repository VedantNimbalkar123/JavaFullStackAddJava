package dao;

import static utils.Dbutils.getConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import pojo.Student;

public class StudentDaoImpl implements IStudentDAO {

    private Connection con;
    private PreparedStatement ps,ps1,ps2,ps3;

    public StudentDaoImpl() throws SQLException {

        con = getConnection();

        String sql =
                "select studentid, name, address, addmissiondate, studentstd " +
                "from Student where studentstd=? and addmissiondate between ? and ?";

        ps = con.prepareStatement(sql);
        System.out.println("Student DAO Created");
        
        String sql1="insert into Student(name, address, addmissiondate, studentstd) values(?,?,?,?)";
   	 ps1=con.prepareStatement(sql1);
   	 System.out.println("student dao Created");
   	 
   	 String sql2="update Student set studentstd=? where studentid=?";
   	 ps2=con.prepareStatement(sql2);
   	 System.out.println("student dao created");
   	 
   	 String sql3="delete from student where studentid=?";
   	 ps3=con.prepareStatement(sql3);
   	 System.out.println("student dao created");
    }

    @Override
    public List<Student> getStudentDetails(String studentstd, String beginDate, String endDate)
            throws SQLException {

        List<Student> list = new ArrayList<>();

        ps.setString(1, studentstd);
        ps.setDate(2, Date.valueOf(beginDate));
        ps.setDate(3, Date.valueOf(endDate));

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Student(
                        rs.getInt("studentid"),
                        rs.getString("name"),
                        rs.getString("address"),
                        rs.getDate("addmissiondate"),
                        rs.getString("studentstd")
                ));
            }
        }
        return list;
    }

	public String addStudentDetails(Student s) throws SQLException {
		ps1.setString(1,s.getName());
		ps1.setString(2,s.getAddress());
		ps1.setDate(3,s.getAddmissiondate());
		ps1.setString(4,s.getStudentstd());
		
		int count=ps1.executeUpdate();
		if(count==1)
		return "Student record inserted";
		else
		return "Student record not inserted";
	}
	
	public String updateStudentDetails(int studentid, String studentstd) throws SQLException {
		ps2.setString(1, studentstd);
		ps2.setInt(2, studentid);
		int count=ps2.executeUpdate();
		if (count==1)
			return "Student record updated successful";
		else
			return "Student record not found";
		
	}

	
	public String deleteStudentDetails(int studentid) throws SQLException {
		ps3.setInt(1, studentid);
		int count=ps3.executeUpdate();
		if(count==1)
			return "Student record deleted";
			else
				return "Student record not deleted";
					
	}
	

    public void close() throws SQLException {
        if (ps != null) ps.close();
        if (ps1 != null) ps.close();
        if (ps2 != null) ps.close();
        if (ps3 != null) ps.close();
        if (con != null) con.close();
        System.out.println("Student DAO Closed");
    }

	

	

}
