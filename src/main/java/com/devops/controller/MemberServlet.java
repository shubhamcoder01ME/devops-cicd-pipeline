
package com.devops.controller;

import com.devops.model.Member;
import com.devops.service.MemberService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/members")
public class MemberServlet extends HttpServlet {

    private final MemberService memberService = new MemberService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String search = request.getParameter("search");

        List<Member> members;

        if (search != null && !search.trim().isEmpty()) {
            members = memberService.searchMembers(search.trim());
        } else {
            members = memberService.getAllMembers();
        }

        request.setAttribute("members", members);

        request.getRequestDispatcher(
                "/WEB-INF/views/members.jsp"
        ).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String plan = request.getParameter("membershipPlan");

        if (name == null || name.isBlank()
                || email == null || email.isBlank()
                || phone == null || phone.isBlank()
                || plan == null || plan.isBlank()) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "All member fields are required."
            );
            return;
        }

        Member member = new Member(
                (int) (System.currentTimeMillis() % 100000),
                name.trim(),
                email.trim(),
                phone.trim(),
                plan.trim(),
                "Active"
        );

        memberService.addMember(member);

        response.sendRedirect(
                request.getContextPath() + "/members"
        );
    }
}
