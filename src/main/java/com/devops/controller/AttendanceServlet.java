
package com.devops.controller;

import com.devops.model.Attendance;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/attendance")
public class AttendanceServlet extends HttpServlet {

    private final List<Attendance> attendanceRecords =
            new ArrayList<>();

    @Override
    public void init() {

        attendanceRecords.add(new Attendance(
                1, 101, "Rahul Sharma",
                LocalDate.now(), LocalTime.of(7, 30), "Present"
        ));

        attendanceRecords.add(new Attendance(
                2, 102, "Amit Kumar",
                LocalDate.now(), LocalTime.of(8, 15), "Present"
        ));

        attendanceRecords.add(new Attendance(
                3, 103, "Priya Singh",
                LocalDate.now(), LocalTime.of(9, 0), "Present"
        ));
    }

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute(
                "attendanceRecords", attendanceRecords
        );

        request.getRequestDispatcher(
                "/WEB-INF/views/attendance.jsp"
        ).forward(request, response);
    }
}
