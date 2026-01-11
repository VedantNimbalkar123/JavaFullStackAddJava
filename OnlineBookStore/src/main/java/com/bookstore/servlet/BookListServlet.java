package com.bookstore.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import com.bookstore.model.Book;
import com.db.util.DBUtil;


@WebServlet("/BookList")
public class BookListServlet<BookList> extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	
		 List<Book> list = new ArrayList<>();

	        try (Connection con = DBUtil.getConnection();
	             Statement st = con.createStatement();
	             ResultSet rs = st.executeQuery("SELECT * FROM book")) {

	            while (rs.next()) {
	                Book b = new Book(
	                    rs.getInt("book_id"),
	                    rs.getString("title"),
	                    rs.getString("author"),
	                    rs.getDouble("price")
	                );
	                list.add(b);
	            }
	        } catch (Exception e) {
	            e.printStackTrace();
	        }

	        request.setAttribute("books", list);
	        request.getRequestDispatcher("books.jsp").forward(request, response);

}
}