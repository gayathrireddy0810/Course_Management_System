# Course Management System

A Java-based web application designed to manage courses efficiently with role-based authentication for Admin and User accounts.

## Project Overview

The Course Management System is a web application developed using Java, JSP, Servlets, JDBC and MySQL. It provides an Admin dashboard for managing courses and a separate User dashboard for viewing course statistics.

The application uses role-based access control to ensure that Admin and User accounts have different permissions.

## Technologies Used

**Backend**
- Java
- JSP (Java Server Pages)
- Servlets
- JDBC

**Frontend**
- HTML5
- CSS3
- JavaScript

**Database**
- MySQL

**Server and IDE**
- Apache Tomcat 9
- Eclipse IDE

## Main Features

### 1. Admin Module

Admin has complete access to the course management system.

- Admin Login
- Admin Dashboard
- View Total Courses
- View Available Courses
- View Unavailable Courses
- View Average Course Fees
- Add New Courses
- Update Course Details
- Delete Courses
- Search Courses
- Manage Course Availability

### 2. User Module

Users have read-only dashboard access.

- User Registration
- User Login
- Separate User Dashboard
- View Total Courses
- View Available Courses
- View Unavailable Courses
- Logout

Users cannot add, edit or delete courses.

### 3. Authentication and Authorization

- Login validation using username and password.
- Password hashing using SHA-256.
- Role-based authentication (ADMIN and USER).
- Session management.
- Protected URLs using AuthenticationFilter.
- Unauthorized access restriction.
- Automatic redirection based on user role.

## Course Information

Each course contains:

- Course ID
- Course Name
- Category
- Duration
- Course Fees
- Description
- Availability Status
- Created Date
- Updated Date

## Project Architecture

The application follows a layered architecture.

```text
Course_Management_Systems
│
├── src/main/java
│   └── com.demo
│       ├── controller
│       │   ├── LoginServlet.java
│       │   ├── RegisterServlet.java
│       │   ├── LogoutServlet.java
│       │   ├── DashboardServlet.java
│       │   ├── UserDashboardServlet.java
│       │   └── CourseServlet.java
│       │
│       ├── dao
│       │   ├── AdminDAO.java
│       │   └── CourseDAO.java
│       │
│       ├── service
│       │   └── AdminService.java
│       │
│       ├── filter
│       │   └── AuthenticationFilter.java
│       │
│       └── util
│           ├── DBConnection.java
│           └── PasswordUtil.java
│
└── src/main/webapp
    ├── login.jsp
    ├── register.jsp
    ├── css
    │   └── style.css
    │
    └── WEB-INF
        ├── web.xml
        └── views
            ├── dashboard.jsp
            ├── user-dashboard.jsp
            ├── courses.jsp
            └── course-form.jsp
```

## Database Configuration

Database Name:

```sql
course_db
```

Main Tables:

**1. admin**
- admin_id
- username
- email
- password_hash
- role
- created_at

**2. categories**
- category_id
- category_name

**3. courses**
- course_id
- course_name
- category_id
- duration
- duration_months
- fees
- description
- available
- created_at
- updated_at

## Installation and Setup

### Step 1: Clone the Repository

```bash
git clone YOUR_GITHUB_REPOSITORY_URL
```

### Step 2: Import into Eclipse

1. Open Eclipse IDE.
2. Select File → Import.
3. Choose Existing Projects into Workspace.
4. Select your project folder.
5. Click Finish.

### Step 3: Configure MySQL

1. Start MySQL Server.
2. Create the database `course_db`.
3. Create the required tables.
4. Update database credentials in `DBConnection.java`.

### Step 4: Configure Apache Tomcat

1. Configure Apache Tomcat 9 in Eclipse.
2. Add the project to the Tomcat server.
3. Verify the server configuration.

### Step 5: Run the Application

1. Right-click the project.
2. Select Run As → Run on Server.
3. Select Apache Tomcat 9.
4. Open the application in your browser.

## User Roles

| Feature | Admin | User |
|---|---|---|
| Login | Yes | Yes |
| Registration | No public Admin registration | Yes |
| Dashboard | Yes | Yes |
| View Course Statistics | Yes | Yes |
| Add Courses | Yes | No |
| Edit Courses | Yes | No |
| Delete Courses | Yes | No |
| Search Courses | Yes | No |
| Manage Availability | Yes | No |

## Application Flow

```text
             Login / Register
                    |
               Authentication
                    |
               Check User Role
                 /       \
             ADMIN       USER
               |          |
        Admin Dashboard  User Dashboard
               |          |
        Manage Courses   View Statistics
        Add / Edit /      Total Courses
        Delete Courses   Available Courses
                         Unavailable Courses
```

## Security Features

- SHA-256 password hashing.
- Session-based login management.
- Role-based access restrictions.
- Authentication filter for protected pages.
- Server-side authorization checks.

**Note:** SHA-256 is used here for this academic project. Production applications should use a password-specific hashing algorithm such as BCrypt or Argon2.

## Future Enhancements

- Course enrollment functionality.
- Student profile management.
- Course search and filtering for users.
- Online payment integration.
- Course completion tracking.
- Email notifications.

## Project Objective

The main objective of this project is to develop a simple and efficient Course Management System that provides secure login, role-based access, course administration and course statistics through a user-friendly web interface.

## Author

Developed as a Java Web Development Project.

## License

This project is developed for educational and learning purposes.