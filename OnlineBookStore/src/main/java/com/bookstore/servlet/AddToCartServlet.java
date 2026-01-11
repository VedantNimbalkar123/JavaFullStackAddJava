package com.bookstore.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/AddToCartServlet")
public class AddToCartServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	 protected void doGet(HttpServletRequest req, HttpServletResponse res)
	            throws IOException {

	        HttpSession session = req.getSession();
	        List<Integer> cart = (List<Integer>) session.getAttribute("cart");

	        if (cart == null) {
	            cart = new ArrayList<>();
	        }

	        cart.add(Integer.parseInt(req.getParameter("id")));
	        session.setAttribute("cart", cart);

	        res.sendRedirect("cart.jsp");
	    }
}
