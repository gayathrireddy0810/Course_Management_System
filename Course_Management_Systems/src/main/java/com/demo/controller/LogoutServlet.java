
package com.demo.controller;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.ServletException;

import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        // Prevent browser from caching protected pages
        resp.setHeader("Cache-Control",
                "no-cache, no-store, must-revalidate");
        resp.setHeader("Pragma", "no-cache");
        resp.setDateHeader("Expires", 0);

        // Get existing session
        HttpSession session = req.getSession(false);

        // Invalidate session
        if (session != null) {
            session.invalidate();
        }

        // Redirect to login page
        resp.sendRedirect(
                req.getContextPath() + "/login"
        );
    }
}
