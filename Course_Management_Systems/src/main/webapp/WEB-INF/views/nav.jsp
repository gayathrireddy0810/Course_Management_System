
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Course Management System</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
</head>

<body>

    <!-- Navigation Bar -->
    <nav class="navbar navbar-expand-lg navbar-dark app-nav">

        <div class="container">

            <a class="navbar-brand fw-bold"
               href="${pageContext.request.contextPath}/dashboard">
                🎓 Course Manager
            </a>

            <div class="d-flex align-items-center gap-3">

                <a class="nav-link text-white"
                   href="${pageContext.request.contextPath}/dashboard">
                    Dashboard
                </a>

                <a class="nav-link text-white"
                   href="${pageContext.request.contextPath}/courses">
                    Courses
                </a>

                <span class="text-white-50 small d-none d-md-inline">
                    Hi, <%= session.getAttribute("admin") %>
                </span>

                <a class="btn btn-sm btn-light"
                   href="${pageContext.request.contextPath}/logout">
                    Logout
                </a>

            </div>
        </div>
    </nav>

</body>
</html>
