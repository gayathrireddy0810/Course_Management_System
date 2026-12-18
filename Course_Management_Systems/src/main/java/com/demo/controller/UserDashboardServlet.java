
package com.demo.controller;

import com.demo.dao.CourseDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import java.io.IOException;

@WebServlet("/user-dashboard")
public class UserDashboardServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CourseDAO dao;

    @Override
    public void init() throws ServletException {
        dao = new CourseDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            String[] stats = dao.stats();

            req.setAttribute("totalCourses", stats[0]);
            req.setAttribute("availableCourses", stats[1]);
            req.setAttribute("unavailableCourses", stats[2]);

            // Fetch ALL courses, available and unavailable
            req.setAttribute("courses", dao.findAll(""));

            req.getRequestDispatcher(
                "/WEB-INF/views/user-dashboard.jsp"
            ).forward(req, resp);

        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException(
                "Unable to load User Dashboard.", e
            );
        }
    }
}
