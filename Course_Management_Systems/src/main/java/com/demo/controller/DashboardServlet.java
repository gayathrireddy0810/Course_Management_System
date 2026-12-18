
package com.demo.controller;

import com.demo.dao.CourseDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import java.io.IOException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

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

        resp.setHeader("Cache-Control",
                "no-cache, no-store, must-revalidate");
        resp.setHeader("Pragma", "no-cache");
        resp.setDateHeader("Expires", 0);

        try {
            String[] stats = dao.stats();

            req.setAttribute("stats", stats);

            req.getRequestDispatcher(
                    "/WEB-INF/views/dashboard.jsp"
            ).forward(req, resp);

        } catch (Exception e) {
            throw new ServletException(
                    "Unable to load Admin Dashboard.", e
            );
        }
    }
}
