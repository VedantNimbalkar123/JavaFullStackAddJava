package pages;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import pojos.Tutorial;

import java.io.IOException;
import java.io.PrintWriter;

import dao.TutorialDaoImpl;

@WebServlet("/tutorial_details")
public class TutorialDetailServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        response.setContentType("text/html");

        HttpSession session = request.getSession();
        TutorialDaoImpl tutDao =
                (TutorialDaoImpl) session.getAttribute("tutorial_details");

        String tutName = request.getParameter("name");

        try (PrintWriter pw = response.getWriter()) {

            // update visits
            tutDao.updateVisits(tutName);

            // get tutorial details
            Tutorial tut = tutDao.getTutorialDetails(tutName);

            pw.print("<h3>" + tut.getTutorialName() + "</h3><br/>");
            pw.print("<h5>Author : " + tut.getAuthor() + "</h5><br/>");
            pw.print("<h5>Publish On : " + tut.getPublishDate() + "</h5><br/>");
            pw.print("<h5>Visits : " + tut.getVisits() + "</h5><br/>");
            pw.print("<h5>Content : " + tut.getContents() + "</h5><br/>");

            pw.print("<h4><a href='tutorials?topic="
                    + session.getAttribute("topic")
                    + "'>Back</a></h4>");

        } catch (Exception e) {
            throw new ServletException(
                    "Error in Servlet : " + getClass().getName(), e);
        }
    }

	}


