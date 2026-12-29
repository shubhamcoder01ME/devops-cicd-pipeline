
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>FitZone - Dashboard</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="layout">

    <aside class="sidebar">
        <h2 class="logo">Fit<span>Zone</span></h2>

        <a href="${pageContext.request.contextPath}/dashboard"
           class="active">Dashboard</a>

        <a href="${pageContext.request.contextPath}/members">Members</a>

        <a href="${pageContext.request.contextPath}/plans">Membership Plans</a>

        <a href="${pageContext.request.contextPath}/payments">Payments</a>

        <a href="${pageContext.request.contextPath}/attendance">Attendance</a>
    </aside>

    <main class="main">

        <div class="topbar">
            <div>
                <h1>Dashboard</h1>
                <p>Welcome to FitZone Gym Management</p>
            </div>
            <strong>Admin</strong>
        </div>

        <section class="cards">

            <div class="card">
                <h3>Total Members</h3>
                <p>${totalMembers}</p>
            </div>

            <div class="card">
                <h3>Active Members</h3>
                <p>${activeMembers}</p>
            </div>

            <div class="card">
                <h3>Membership Plans</h3>
                <p>${totalPlans}</p>
            </div>

            <div class="card">
                <h3>Total Payments</h3>
                <p>₹${totalPayments}</p>
            </div>

        </section>

        <section class="table-container">
            <h2>Recent Members</h2>

            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Email</th>
                        <th>Phone</th>
                        <th>Plan</th>
                        <th>Status</th>
                    </tr>
                </thead>

                <tbody>
                    <c:forEach var="member" items="${recentMembers}">
                        <tr>
                            <td>${member.id}</td>
                            <td>${member.name}</td>
                            <td>${member.email}</td>
                            <td>${member.phone}</td>
                            <td>${member.membershipPlan}</td>
                            <td>${member.status}</td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </section>

    </main>

</div>

</body>
</html>
