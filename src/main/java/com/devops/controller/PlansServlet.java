
package com.devops.controller;

import com.devops.util.SampleData;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/plans")
public class PlansServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("plans", SampleData.getPlans());

        request.getRequestDispatcher(
                "/WEB-INF/views/plans.jsp"
        ).forward(request, response);
    }
}
