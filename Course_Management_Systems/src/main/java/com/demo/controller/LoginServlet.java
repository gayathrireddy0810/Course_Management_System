
package com.demo.controller;

import com.demo.service.AdminService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private AdminService adminService;

    @Override
    public void init() throws ServletException {
        adminService = new AdminService();

        System.out.println("====================================");
        System.out.println("LOGIN SERVLET INITIALIZED");
        System.out.println("ROLE-BASED LOGIN ENABLED");
        System.out.println("====================================");
    }

    // Display Login Page
    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        System.out.println("LOGIN PAGE REQUESTED");

        HttpSession session = req.getSession(false);

        if (session != null &&
            session.getAttribute("admin") != null) {

            String role = (String) session.getAttribute("role");

            System.out.println("EXISTING SESSION USER: "
                    + session.getAttribute("admin"));
            System.out.println("EXISTING SESSION ROLE: " + role);

            if ("ADMIN".equals(role)) {

                resp.sendRedirect(
                        req.getContextPath() + "/dashboard"
                );
                return;

            } else if ("USER".equals(role)) {

                resp.sendRedirect(
                        req.getContextPath() + "/user-dashboard"
                );
                return;

            } else {
                session.invalidate();
            }
        }

        req.getRequestDispatcher("/login.jsp")
           .forward(req, resp);
    }

    // Process Login
    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        System.out.println("====================================");
        System.out.println("NEW ROLE-BASED LOGIN SERVLET RUNNING");
        System.out.println("====================================");

        req.setCharacterEncoding("UTF-8");

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        if (username == null || username.trim().isEmpty()
                || password == null || password.isEmpty()) {

            req.setAttribute(
                    "error",
                    "Please enter username and password."
            );

            req.getRequestDispatcher("/login.jsp")
               .forward(req, resp);

            return;
        }

        try {

            // Authenticate and retrieve role from database
            String role = adminService.loginAdmin(
                    username.trim(),
                    password
            );

            // Debug output
            System.out.println("LOGIN USER: " + username);
            System.out.println("LOGIN ROLE: " + role);

            if ("ADMIN".equals(role) || "USER".equals(role)) {

                // Remove previous session
                HttpSession oldSession = req.getSession(false);

                if (oldSession != null) {
                    oldSession.invalidate();
                }

                // Create new session
                HttpSession session = req.getSession(true);

                session.setAttribute("admin", username.trim());
                session.setAttribute("role", role);

                session.setMaxInactiveInterval(30 * 60);

                System.out.println("SESSION CREATED");
                System.out.println("SESSION USER: "
                        + session.getAttribute("admin"));
                System.out.println("SESSION ROLE: "
                        + session.getAttribute("role"));

                // Redirect according to role
                if ("ADMIN".equals(role)) {

                    System.out.println(
                            "REDIRECTING TO ADMIN DASHBOARD"
                    );

                    resp.sendRedirect(
                            req.getContextPath() + "/dashboard"
                    );

                } else {

                    System.out.println(
                            "REDIRECTING TO USER DASHBOARD"
                    );

                    resp.sendRedirect(
                            req.getContextPath() + "/user-dashboard"
                    );
                }

            } else {

                System.out.println("LOGIN FAILED");

                req.setAttribute(
                        "error",
                        "Invalid username or password."
                );

                req.getRequestDispatcher("/login.jsp")
                   .forward(req, resp);
            }

        } catch (Exception e) {

            e.printStackTrace();

            throw new ServletException(
                    "Unable to sign in. Check database configuration.",
                    e
            );
        }
    }
}
