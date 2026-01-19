package com.itp.servlet;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

public class EmployeeSearchServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String SQL =
        "SELECT id, name, job, sal FROM employee WHERE id=?";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        // 1️⃣ Include Header
        RequestDispatcher rd1 = req.getRequestDispatcher("/header");
        rd1.include(req, res);

        int eno = Integer.parseInt(req.getParameter("eno"));

        try {
            // 2️⃣ Load Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 3️⃣ Get Connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/db1?useSSL=false&serverTimezone=UTC",
                "root",
                "Root"
            );

            PreparedStatement ps = con.prepareStatement(SQL);
            ps.setInt(1, eno);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                out.println(
                    "<div style='text-align:center; margin-top:20px;'>"
                  + "<div style='background:blue;color:white;"
                  + "display:inline-block;padding:15px;"
                  + "border-radius:6px;text-align:left;'>"
                  + "Employee number :: " + rs.getInt("id") + "<br>"
                  + "Employee name :: " + rs.getString("name") + "<br>"
                  + "Employee Desg :: " + rs.getString("job") + "<br>"
                  + "Employee Salary :: " + rs.getFloat("sal")
                  + "</div></div>"
                );
            } else {
                out.println(
                    "<h2 style='color:red;text-align:center;'>INVALID CREDENTIALS</h2>"
                );
            }

            // 4️⃣ Close resources
            rs.close();
            ps.close();
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h3 style='color:red'>Database Error</h3>");
        }

        // 5️⃣ Include Footer
        RequestDispatcher rd2 = req.getRequestDispatcher("/footer");
        rd2.include(req, res);
    }
}
