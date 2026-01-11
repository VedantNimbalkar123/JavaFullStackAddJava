package com.itp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/searchEmployee")
public class EmployeeSearchServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String GET_EMP_BY_ENO =
            "SELECT ID, NAME, SAL, JOB FROM EMPLOYEE WHERE ID=?";

    @Override
    public void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // get PrintWriter
        PrintWriter pw = res.getWriter();

        // set response content type
        res.setContentType("text/html");

        // read form data
        int no = Integer.parseInt(req.getParameter("eno"));

        try {
            // load JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // establish connection
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/db1",
                    "root",
                    "Root"
            );

            // create PreparedStatement
            PreparedStatement ps = con.prepareStatement(GET_EMP_BY_ENO);
            ps.setInt(1, no);

            // execute query
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                pw.println("<h2>Employee Details</h2>");
                pw.println("ID : " + rs.getInt(1) + "<br>");
                pw.println("Name : " + rs.getString(2) + "<br>");
                pw.println("Salary : " + rs.getFloat(3) + "<br>");
                pw.println("Job : " + rs.getString(4) + "<br>");
            } else {
                pw.println("<h2 style='color:red'>Employee Not Found</h2>");
            }

            // close resources
            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            pw.println("<h2 style='color:red'>Internal Error</h2>");
        }

        pw.close();
    }
}
