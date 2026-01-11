package pages;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/firsturl")
public class FirstServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		
		PrintWriter pw=res.getWriter();
		res.setContentType("text/html");
		
		String name=req.getParameter("pname");
		String fname=req.getParameter("fname");
		String addrs=req.getParameter("address");
		String ms=req.getParameter("ms");
		// Create/Access Session object for current request
		HttpSession ses=req.getSession();
	     //keep form1/req1 data in Session obj as session attribute values
		ses.setAttribute("name", name);
		ses.setAttribute("fname", fname);
		ses.setAttribute("addrs", addrs);
		ses.setAttribute("ms", ms);
		
		//generate form2 based on marital status value
		
		if(ms.equalsIgnoreCase("married")) {
			pw.println("<form action='secondurl'method='POST'>");
			pw.println("<table align='center'bgcolor='green'>");
			pw.println("<tr><td>spouse name :: </td><td><input type='text' name='f2t1'></td></tr>");
	         pw.println("<tr><td>No.of kids :: </td><td><input type='text' name='f2t2'></td></tr>");
	         pw.println("<tr><td><input type='submit' value='register'></td><td><input type='reset' value='cancel'></td></tr>");
	         pw.println("</table>");
	         pw.println("</form>");
	        
		}else{
	        	 pw.println("<form action='secondurl'method='POST'>");
	        	  pw.println("<table align='center' bgcolor='pink'>");
	              pw.println("<tr><td>Why do u want to marry :: </td><td><input type='text' name='f2t1'></td></tr>");
	              pw.println("<tr><td>When do u want to marry :: </td><td><input type='text' name='f2t2'></td></tr>");
	              pw.println("<tr><td><input type='submit' value='register'></td><td><input type='reset' value='cancel'></td></tr>");
	              pw.println("</table>");
	              pw.println("</form>");
	          }
	     pw.println("<br><br> session id::"+ses.getId()+"</br>");

	     //close stream
	          pw.close();
	         }//doGet(-,-)
		}
		
		
	


