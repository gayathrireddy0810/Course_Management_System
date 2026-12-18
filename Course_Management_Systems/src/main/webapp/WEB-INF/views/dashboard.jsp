
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String admin = (String) session.getAttribute("admin");

    if (admin == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard | Course Management</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="dashboard-layout">

    <!-- Sidebar -->
    <aside class="sidebar">
        <h2>🎓 Course Admin</h2>

        <nav>
            <a class="active"
               href="${pageContext.request.contextPath}/dashboard">
                Dashboard
            </a>

            <a href="${pageContext.request.contextPath}/courses">
                Manage Courses
            </a>

            <a href="${pageContext.request.contextPath}/courses?action=new">
                Add New Course
            </a>

            <a href="${pageContext.request.contextPath}/logout">
                Logout
            </a>
        </nav>
    </aside>

    <!-- Main Content -->
    <main class="dashboard-main">

        <header class="dashboard-header">
            <div>
                <h1>Dashboard</h1>
                <p>Welcome to your Course Management System</p>
            </div>

            <div class="admin-profile">
                👤 <%= admin %>
            </div>
        </header>

        <section class="welcome-card">
            <h2>Welcome, <%= admin %>!</h2>
            <p>Manage your courses and monitor course statistics here.</p>
        </section>

        <!-- Statistics Cards -->
        <section class="stats-grid">

            <div class="stat-card">
                <div class="stat-icon">📚</div>
                <h3>Total Courses</h3>
                <p>${stats[0]}</p>
            </div>

            <div class="stat-card">
                <div class="stat-icon">✅</div>
                <h3>Available Courses</h3>
                <p>${stats[1]}</p>
            </div>

            <div class="stat-card">
                <div class="stat-icon">⏸️</div>
                <h3>Unavailable Courses</h3>
                <p>${stats[2]}</p>
            </div>

            <div class="stat-card">
                <div class="stat-icon">💰</div>
                <h3>Average Course Fees</h3>
                <p>₹${stats[3]}</p>
            </div>

        </section>

        <!-- Quick Actions -->
        <section class="quick-actions">
            <h2>Quick Actions</h2>

            <div class="action-buttons">
                <a href="${pageContext.request.contextPath}/courses"
                   class="action-btn">
                    View All Courses
                </a>

                <a href="${pageContext.request.contextPath}/courses?action=new"
                   class="action-btn">
                    + Add New Course
                </a>
            </div>
        </section>

        <footer>
            © 2026 Course Management System
        </footer>

    </main>

</div>

</body>
</html>
