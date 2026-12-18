
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>User Dashboard</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

<div class="user-dashboard-container">

    <!-- SIDEBAR -->
    <aside class="user-sidebar">

        <h2>🎓 Course System</h2>

        <nav>
            <a class="active"
               href="${pageContext.request.contextPath}/user-dashboard">
                🏠 Dashboard
            </a>

            <a href="${pageContext.request.contextPath}/logout">
                🚪 Logout
            </a>
        </nav>

    </aside>


    <!-- MAIN CONTENT -->
    <main class="user-main-content">

        <h1>User Dashboard</h1>

        <p class="user-subtitle">
            Welcome,
            <c:out value="${sessionScope.admin}" />!
        </p>


        <!-- COURSE STATISTICS -->
        <div class="user-stats-container">

            <div class="user-stat-card">
                <div class="user-stat-icon">📚</div>
                <h3>Total Courses</h3>
                <h2>${totalCourses}</h2>
            </div>

            <div class="user-stat-card">
                <div class="user-stat-icon">✅</div>
                <h3>Available Courses</h3>
                <h2>${availableCourses}</h2>
            </div>

            <div class="user-stat-card">
                <div class="user-stat-icon">❌</div>
                <h3>Unavailable Courses</h3>
                <h2>${unavailableCourses}</h2>
            </div>

        </div>


        <!-- ALL COURSES -->
        <section class="user-courses-section">

            <h2>All Courses</h2>

            <p>
                View all available and unavailable courses.
            </p>

            <div class="table-container">

                <table class="user-courses-table">

                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Course Name</th>
                            <th>Category</th>
                            <th>Duration</th>
                            <th>Fees</th>
                            <th>Description</th>
                            <th>Status</th>
                        </tr>
                    </thead>

                    <tbody>

                        <c:choose>

                            <c:when test="${not empty courses}">

                                <c:forEach var="course" items="${courses}">

                                    <tr>

                                        <td>
                                            ${course.courseId}
                                        </td>

                                        <td>
                                            <strong>
                                                <c:out value="${course.courseName}" />
                                            </strong>
                                        </td>

                                        <td>
                                            <c:out value="${course.categoryName}" />
                                        </td>

                                        <td>
                                            ${course.durationMonths} Months
                                        </td>

                                        <td>
                                            ₹${course.fees}
                                        </td>

                                        <td>
                                            <c:out value="${course.description}" />
                                        </td>

                                        <td>

                                            <c:choose>

                                                <c:when test="${course.available}">
                                                    <span class="status status-available">
                                                        Available
                                                    </span>
                                                </c:when>

                                                <c:otherwise>
                                                    <span class="status status-unavailable">
                                                        Unavailable
                                                    </span>
                                                </c:otherwise>

                                            </c:choose>

                                        </td>

                                    </tr>

                                </c:forEach>

                            </c:when>

                            <c:otherwise>

                                <tr>
                                    <td colspan="7" class="empty-message">
                                        No courses have been added yet.
                                    </td>
                                </tr>

                            </c:otherwise>

                        </c:choose>

                    </tbody>

                </table>

            </div>

        </section>


        <!-- FOOTER -->
        <footer>
            © 2026 Course Management System
        </footer>

    </main>

</div>

</body>
</html>
