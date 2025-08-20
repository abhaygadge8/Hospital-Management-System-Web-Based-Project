package com.hchms.servlets;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import java.io.IOException;

public class DashboardServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String role = request.getParameter("role");
        if (role == null) {
            response.sendRedirect("html/login.html");
        } else if (role.equals("doctor")) {
            response.sendRedirect("html/doctor_dashboard.html");
        } else if (role.equals("receptionist")) {
            response.sendRedirect("html/receptionist_dashboard.html");
        } else {
            response.sendRedirect("html/patient_dashboard.html");
        }
    }
}