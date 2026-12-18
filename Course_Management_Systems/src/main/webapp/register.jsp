 
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Registration | Course Management System</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>

<div class="login-container">

    <div class="login-card">

        <div class="login-icon">🎓</div>

        <h1>Create Account</h1>
        <p class="subtitle">Register as a Course Administrator</p>

        <% if (request.getAttribute("error") != null) { %>
            <div class="error-message">
                <%= request.getAttribute("error") %>
            </div>
        <% } %>

        <form action="${pageContext.request.contextPath}/register"
              method="post">

            <div class="form-group">
                <label for="username">Username</label>
                <input type="text"
                       id="username"
                       name="username"
                       placeholder="Choose a username"
                       minlength="3"
                       maxlength="50"
                       required>
            </div>

            <div class="form-group">
                <label for="email">Email Address</label>
                <input type="email"
                       id="email"
                       name="email"
                       placeholder="Enter your email"
                       maxlength="100"
                       required>
            </div>

            <div class="form-group">
                <label for="password">Password</label>
                <input type="password"
                       id="password"
                       name="password"
                       placeholder="Create a password"
                       minlength="8"
                       required>
            </div>

            <div class="form-group">
                <label for="confirmPassword">Confirm Password</label>
                <input type="password"
                       id="confirmPassword"
                       name="confirmPassword"
                       placeholder="Re-enter your password"
                       minlength="8"
                       required>
            </div>

            <button type="submit" class="login-btn">
                Register
            </button>

        </form>

        <p class="register-link">
            Already have an account?
            <a href="${pageContext.request.contextPath}/login">
                Login Here
            </a>
        </p>

        <p class="footer-text">
            © 2026 Course Management System
        </p>

    </div>

</div>

</body>
</html>