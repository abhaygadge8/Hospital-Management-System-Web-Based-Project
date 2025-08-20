package com.hchms.servlets;

import java.io.*;

import java.sql.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class MedicalViewServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String patientName = request.getParameter("patient_name");
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        // HTML structure begins
        out.println("<!DOCTYPE html><html><head><title>Medical History</title>");
        out.println("<style>");
        out.println("body { font-family: 'Segoe UI'; background: #f0f8ff; padding: 20px; }");
        out.println("table { width: 100%; border-collapse: collapse; background: white; box-shadow: 0 0 10px rgba(0,0,0,0.1); }");
        out.println("th, td { padding: 12px; border-bottom: 1px solid #ddd; text-align: left; }");
        out.println("th { background-color: #007BFF; color: white; }");
        out.println("tr:hover { background-color: #f9f9f9; }");
        out.println("h2 { color: #007BFF; }");
        out.println("</style></head><body>");
        out.println("<h2>Medical History for Patient Name: " + patientName + "</h2>");

        try {
            Connection con=DBConnection.getConnection();
            String query = "SELECT id, doctor_name, date FROM appointments WHERE patient_name = ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, patientName);
            ResultSet rs = ps.executeQuery();

            out.println("<table><tr><th>id </th><th>doctor_name</th><th>date</th></tr>");
            boolean found = false;
            while (rs.next()) {
                found = true;
                out.println("<tr><td>" + rs.getString("id") + "</td>");
                out.println("<td>" + rs.getString("doctor_name") + "</td>");
                out.println("<td>" + rs.getDate("date") + "</td></tr>");
            }
            if (!found) {
                out.println("<tr><td colspan='3'>No records found for this patient ID.</td></tr>");
            }
            out.println("</table>");

            con.close();
        } catch (Exception e) {
            out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
        }

        out.println("</body></html>");
        out.close();
    }
}
