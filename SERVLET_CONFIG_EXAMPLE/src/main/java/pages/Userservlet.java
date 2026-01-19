package pages;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import pojo.User;

import java.io.IOException;

import dao.UserDao;


@WebServlet("/addUser")
public class Userservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		 User user = new User();
	        user.setName("Vedant");

	        UserDao dao = new UserDao();
	        dao.saveUser(user);

	        response.setContentType("text/html");
	        response.getWriter()
	                .println("<h2>User inserted successfully</h2>");
	    }
	
	}


