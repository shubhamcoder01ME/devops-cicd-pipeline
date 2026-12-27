
package com.devops.controller;

import com.devops.service.DashboardService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    private final DashboardService dashboardService =
            new DashboardService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Get dashboard statistics
        request.setAttribute("totalMembers",
                dashboardService.getTotalMembers());

        request.setAttribute("activeMembers",
                dashboardService.getActiveMembers());

        request.setAttribute("monthlyRevenue",
                dashboardService.getMonthlyRevenue());

        // Forward request to dashboard JSP
        request.getRequestDispatcher(
                "/WEB-INF/views/dashboard.jsp"
        ).forward(request, response);
    }
}
