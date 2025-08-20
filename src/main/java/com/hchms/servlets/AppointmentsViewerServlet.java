package com.hchms.servlets;

import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.sql.*;

public class AppointmentsViewerServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try (Connection conn = DBConnection.getConnection()) {
            String query = "SELECT * FROM appointments";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            out.println("<html><head><title>All Appointments</title><link rel=\"stylesheet\" type=\"text/css\" href=\"../css/style.css\"></head><body>");
            out.println("<h2>All Appointments</h2>");
            out.println("<table border='1' cellpadding='10'><tr><th>Patient</th><th>Doctor</th><th>Date</th><th>Time</th></tr>");

            while (rs.next()) {
                out.println("<tr><td>" + rs.getString("patient_name") + "</td>"
                        + "<td>" + rs.getString("doctor_name") + "</td>"
                        + "<td>" + rs.getString("date") + "</td>"
                        + "<td>" + rs.getString("time") + "</td></tr>");
            }

            out.println("</table></body></html>");
        } catch (Exception e) {
            out.println("<h3>Error: " + e.getMessage() + "</h3>");
            e.printStackTrace(out);
        }
    }
}
