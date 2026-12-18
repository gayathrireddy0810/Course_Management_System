
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Course Form | Course Management System</title>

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

            <a href="${pageContext.request.contextPath}/courses">
                Manage Courses
            </a>

            <a class="active"
               href="${pageContext.request.contextPath}/courses?action=new">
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
                <h1>
                    <c:choose>
                        <c:when test="${course.courseId > 0}">
                            Edit Course
                        </c:when>
                        <c:otherwise>
                            Add New Course
                        </c:otherwise>
                    </c:choose>
                </h1>

                <p>Enter the course information below.</p>
            </div>

            <a class="action-btn"
               href="${pageContext.request.contextPath}/courses">
                Back to Courses
            </a>
        </header>

        <!-- Error Message -->
        <c:if test="${not empty error}">
            <div class="error-message">
                <c:out value="${error}"/>
            </div>
        </c:if>

        <!-- Course Form -->
        <div class="course-form-container">

            <form action="${pageContext.request.contextPath}/courses"
                  method="post">

                <c:choose>
                    <c:when test="${course.courseId > 0}">
                        <input type="hidden" name="action" value="update">
                        <input type="hidden" name="id"
                               value="${course.courseId}">
                    </c:when>

                    <c:otherwise>
                        <input type="hidden" name="action" value="save">
                    </c:otherwise>
                </c:choose>

                <div class="form-group">
                    <label for="courseName">Course Name</label>

                    <input type="text"
                           id="courseName"
                           name="courseName"
                           value="<c:out value='${course.courseName}'/>"
                           placeholder="Enter course name"
                           maxlength="150"
                           required>
                </div>

                <div class="form-group">
                    <label for="categoryId">Course Category</label>

                    <select id="categoryId"
                            name="categoryId"
                            required>

                        <option value="">-- Select Category --</option>

                        <c:forEach var="category" items="${categories}">
                            <option value="${category[0]}"
                                <c:if test="${course.categoryId != null && course.categoryId == category[0]}">
                                    selected
                                </c:if>>
                                <c:out value="${category[1]}"/>
                            </option>
                        </c:forEach>

                    </select>
                </div>

                <div class="form-group">
                    <label for="durationMonths">Duration (Months)</label>

                    <input type="number"
                           id="durationMonths"
                           name="durationMonths"
                           value="${course.durationMonths > 0 ? course.durationMonths : ''}"
                           placeholder="Enter duration"
                           min="1"
                           required>
                </div>

                <div class="form-group">
                    <label for="fees">Course Fees (₹)</label>

                    <input type="number"
                           id="fees"
                           name="fees"
                           value="${course.fees}"
                           placeholder="Enter course fees"
                           min="0"
                           step="0.01"
                           required>
                </div>

                <div class="form-group">
                    <label for="description">Course Description</label>

                    <textarea id="description"
                              name="description"
                              rows="5"
                              placeholder="Enter course description"
                              required><c:out value="${course.description}"/></textarea>
                </div>

                <div class="availability-group">
                    <input type="checkbox"
                           id="available"
                           name="available"
                           value="true"
                           <c:if test="${course == null || course.available}">
                               checked
                           </c:if>>

                    <label for="available">
                        Course Available
                    </label>
                </div>

                <div class="form-buttons">

                    <button type="submit" class="save-btn">
                        <c:choose>
                            <c:when test="${course.courseId > 0}">
                                Update Course
                            </c:when>
                            <c:otherwise>
                                Save Course
                            </c:otherwise>
                        </c:choose>
                    </button>

                    <a href="${pageContext.request.contextPath}/courses"
                       class="cancel-btn">
                        Cancel
                    </a>

                </div>

            </form>

        </div>

        <footer>
            © 2026 Course Management System
        </footer>

    </main>

</div>

</body>
</html>
