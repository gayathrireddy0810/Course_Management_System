
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Manage Courses | Course Management System</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="dashboard-layout">

    <!-- Sidebar -->
    <aside class="sidebar">
        <h2>🎓 Course Admin</h2>

        <nav>
            <a href="${pageContext.request.contextPath}/dashboard">
                Dashboard
            </a>

            <a class="active"
               href="${pageContext.request.contextPath}/courses">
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
                <h1>Manage Courses</h1>
                <p>View, search, edit and delete courses.</p>
            </div>

            <a class="action-btn"
               href="${pageContext.request.contextPath}/courses?action=new">
                + Add Course
            </a>
        </header>

        <!-- Success Message -->
        <c:if test="${not empty sessionScope.flash}">
            <div class="success-message">
                <c:out value="${sessionScope.flash}"/>
            </div>
            <c:remove var="flash" scope="session"/>
        </c:if>

        <!-- Error Message -->
        <c:if test="${not empty error}">
            <div class="error-message">
                <c:out value="${error}"/>
            </div>
        </c:if>

        <!-- Search -->
        <div class="course-search">
            <form action="${pageContext.request.contextPath}/courses"
                  method="get">

                <input type="text"
                       name="q"
                       placeholder="Search course or category..."
                       value="<c:out value='${param.q}'/>">

                <button type="submit" class="search-btn">
                    Search
                </button>

                <a class="reset-btn"
                   href="${pageContext.request.contextPath}/courses">
                    Reset
                </a>
            </form>
        </div>

        <!-- Course Table -->
        <div class="table-container">

            <table class="course-table">

                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Course Name</th>
                        <th>Category</th>
                        <th>Duration</th>
                        <th>Fees</th>
                        <th>Availability</th>
                        <th>Actions</th>
                    </tr>
                </thead>

                <tbody>

                    <c:forEach var="course" items="${courses}">

                        <tr>
                            <td><c:out value="${course.courseId}"/></td>

                            <td>
                                <strong>
                                    <c:out value="${course.courseName}"/>
                                </strong>
                            </td>

                            <td>
                                <c:out value="${course.categoryName}"/>
                            </td>

                            <td>
                                <c:out value="${course.durationMonths}"/> Months
                            </td>

                            <td>
                                ₹<c:out value="${course.fees}"/>
                            </td>

                            <td>
                                <c:choose>
                                    <c:when test="${course.available}">
                                        <span class="status available">
                                            Available
                                        </span>
                                    </c:when>

                                    <c:otherwise>
                                        <span class="status unavailable">
                                            Unavailable
                                        </span>
                                    </c:otherwise>
                                </c:choose>
                            </td>

                            <td>
                                <div class="table-actions">

                                    <a class="edit-btn"
                                       href="${pageContext.request.contextPath}/courses?action=edit&id=${course.courseId}">
                                        Edit
                                    </a>

                                    <form action="${pageContext.request.contextPath}/courses"
                                          method="post"
                                          onsubmit="return confirm('Are you sure you want to delete this course?');">

                                        <input type="hidden"
                                               name="action"
                                               value="delete">

                                        <input type="hidden"
                                               name="id"
                                               value="${course.courseId}">

                                        <button type="submit"
                                                class="delete-btn">
                                            Delete
                                        </button>
                                    </form>

                                </div>
                            </td>
                        </tr>

                    </c:forEach>

                    <c:if test="${empty courses}">
                        <tr>
                            <td colspan="7" class="empty-message">
                                No courses found.
                            </td>
                        </tr>
                    </c:if>

                </tbody>

            </table>

        </div>

        <footer>
            © 2026 Course Management System
        </footer>

    </main>

</div>

</body>
</html>
