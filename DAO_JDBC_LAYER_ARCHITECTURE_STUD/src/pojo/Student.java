package pojo;

import java.sql.Date;

public class Student {
	
	 private int studentid ;
	 private String name;
	 private String address;
	 private Date  addmissiondate;
	 private String studentstd;
	 
	 public Student(int studentid, String name,String address, Date addmissiondate,String studentstd) {
		super();
		this.studentid = studentid;
		this.name = name;
		this.address = address;
		this.addmissiondate = addmissiondate;
		this.studentstd = studentstd;
	 }
	


	 @Override
	 public String toString() {
		return "Student [studentid=" + studentid + ", name=" + name + ", address=" + address + ", addmissiondate="
				+ addmissiondate + ", studentstd=" + studentstd + "]";
	 }
	 public int getStudentid() {
		 return studentid;
	 }
	 public void setStudentid(int studentid) {
		 this.studentid = studentid;
	 }
	 public String getName() {
		 return name;
	 }
	 public void setName(String name) {
		 this.name = name;
	 }
	 public String getAddress() {
		 return address;
	 }
	 public void setAddress(String address) {
		 this.address = address;
	 }
	 public Date getAddmissiondate() {
		 return addmissiondate;
	 }
	 public void setAddmissiondate(Date addmissiondate) {
		 this.addmissiondate = addmissiondate;
	 }
	 public String getStudentstd() {
		 return studentstd;
	 }
	 public void setStudentstd(String studentstd) {
		 this.studentstd = studentstd;
	 }
	 
	 
}
