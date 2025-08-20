package com.hchms.servlets;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class AppointmentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String patientName = request.getParameter("patientName");
        String doctorName = request.getParameter("doctorName");
        String date = request.getParameter("appointmentDate");
        String time = request.getParameter("appointmentTime");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO appointments (patient_name, doctor_name, date, time) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, patientName);
            stmt.setString(2, doctorName);
            stmt.setString(3, date);
            stmt.setString(4, time);

            int result = stmt.executeUpdate();
            if (result > 0) {
                out.println("<h2>Appointment Booked Successfully!</h2>");
            } else {
                out.println("<h2>Failed to book appointment.</h2>");
            }
        } catch (Exception e) {
            out.println("<h2>Error: " + e.getMessage() + "</h2>");
            e.printStackTrace(out);
        }
    }
}
