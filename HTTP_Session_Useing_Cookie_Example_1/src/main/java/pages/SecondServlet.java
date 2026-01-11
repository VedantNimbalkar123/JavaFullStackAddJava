package pages;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;


@WebServlet("/secondurl")
public class SecondServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		PrintWriter pw=res.getWriter();
		//set response content type
		res.setContentType("text/html");
		
		 // read form2/req2 data
	     String f2val1 = req.getParameter("f2t1");
	     String f2val2 = req.getParameter("f2t2");
	     
	     // Get access to HttpSession object
	     HttpSession ses = req.getSession(false);
	  // read form1/req1 from the Session attributes (session tracking)
	     String name = (String)ses.getAttribute("name");
	     String fname = (String)ses.getAttribute("fname");
	     String addrs = (String)ses.getAttribute("addrs");
	     String ms = (String)ses.getAttribute("ms");
	     
	     // display form1/req1 data
	     pw.println("<h1 style='color:violet'>Two forms/requestsdata</h1>");
	     pw.println("<br><b> from1/req1 data :: "+name+"...."+fname+"....."+addrs+"....."+ms);
	     pw.println("<br><b> from2/req2 data :: "+f2val1+"...."+f2val2);
	     // invalidate the session
	     ses.invalidate();
	  // add home hyperlink
	     
	     pw.println("<br><a href='person_details.html'>Home</a>");
	     pw.println("<br><br> session id::"+ses.getId()+"</br>");

	     // close stream
	     pw.close();
	}

}
