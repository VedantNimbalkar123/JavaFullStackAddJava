package com.itp.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class VaccineEligibilityCheckServlet extends HttpServlet {

	@Override
	public void doGet(HttpServletRequest req,HttpServletResponse res)throws ServletException, IOException {
   //get PrintWriter
	PrintWriter pw=res.getWriter();
	//set response conten type
	res.setContentType("text/html");
	//read from form data (req parameter values)
	String name=req.getParameter("pname");
	 String ageStr = req.getParameter("page");
	String addrs=req.getParameter("paddrs");
	 int age = 0;
     if(ageStr != null && !ageStr.equals(""))
         age = Integer.parseInt(ageStr);
	//write b.logic (request processing logic)
	if(age<18)
		pw.println("<h1 style='color:red;text-align:center'>Mr/Miss/Mrs."+name+"u r not elgible for Corona vaccination</h1>");
	else
		 pw.println("<h1 style='color:green;text-align:center'>Mr/Miss/Mrs."+name+" U r elgible for Corona Vaccination, Make it happen </h1>");
      //add home hyperlink(graphical Hyperlink)
	pw.println("<a href='http://localhost:8082/Corona_Vaccine_Eligibility_commnication_using_link/page.html'><img src='images/home1.jpg'></a>");

	//close stream
	pw.close();

}//doGet(-,-)
}