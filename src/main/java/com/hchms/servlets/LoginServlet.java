package com.hchms.servlets;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

public class LoginServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        try (Connection conn = DBConnection.getConnection()) {
            PreparedStatement stmt = conn.prepareStatement("SELECT * FROM users WHERE email=? AND password=? AND role=?");
            stmt.setString(1, email);
            stmt.setString(2, password);
            stmt.setString(3, role);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                if (role.equalsIgnoreCase("doctor")) {
                    response.sendRedirect("doctor_dashboard.html");
                } else if (role.equalsIgnoreCase("receptionist")) {
                    response.sendRedirect("receptionist_dashboard.html");
                } else {
                    response.sendRedirect("patient_dashboard.html");
                }
            } else {
                response.getWriter().println("<html><head></head><body><h1>Invalid credentials.</h1> <a href='login.html'>Try again</a></body></html>");
            }
        } catch (SQLException e) {
            throw new ServletException("Database error.", e);
        }
    }
}