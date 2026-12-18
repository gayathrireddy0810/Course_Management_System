
package com.demo.controller;

import com.demo.dao.CourseDAO;
import com.demo.model.Course;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLIntegrityConstraintViolationException;

@WebServlet("/courses")
public class CourseServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private CourseDAO dao;

    @Override
    public void init() throws ServletException {
        dao = new CourseDAO();
    }

    // Display Courses, Add Form and Edit Form
    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse resp)
            throws ServletException, IOException {

        try {
            String action = req.getParameter("action");

            if ("new".equals(action)) {
                showForm(req, resp, new Course());

            } else if ("edit".equals(action)) {

                int id = Integer.parseInt(req.getParameter("id"));

                if (id <= 0) {
                    resp.sendRedirect(req.getContextPath() + "/courses");
                    return;
                }

                Course course = dao.findById(id);

                if (course == null) {
                    resp.sendRedirect(req.getContextPath() + "/courses");
                    return;
                }

                showForm(req, resp, course);

            } else {

                req.setAttribute("courses",
                        dao.findAll(req.getParameter("q")));

                req.getRequestDispatcher(
                        "/WEB-INF/views/courses.jsp"
                ).forward(req, resp);
            }

        } catch (NumberFormatException e) {
            resp.sendRedirect(req.getContextPath() + "/courses");

        } catch (Exception e) {
            throw new ServletException("Unable to load courses.", e);
        }
    }

    // Save, Update and Delete Courses
    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String action = req.getParameter("action");
        Course course = new Course();

        try {

            if ("delete".equals(action)) {

                int id = Integer.parseInt(req.getParameter("id"));

                if (id <= 0) {
                    throw new IllegalArgumentException("Invalid course ID");
                }

                dao.delete(id);

                req.getSession().setAttribute(
                        "flash", "Course deleted successfully."
                );

            } else if ("save".equals(action) || "update".equals(action)) {

                if ("update".equals(action)) {
                    int id = Integer.parseInt(req.getParameter("id"));

                    if (id <= 0) {
                        throw new IllegalArgumentException("Invalid course ID");
                    }

                    course.setCourseId(id);
                }

                read(req, course);

                if ("update".equals(action)) {
                    dao.update(course);

                    req.getSession().setAttribute(
                            "flash", "Course updated successfully."
                    );

                } else {
                    dao.save(course);

                    req.getSession().setAttribute(
                            "flash", "Course added successfully."
                    );
                }

            } else {
                throw new IllegalArgumentException("Invalid action");
            }

            resp.sendRedirect(req.getContextPath() + "/courses");

        } catch (IllegalArgumentException e) {

            req.setAttribute("error",
                    "Enter valid course details, duration and fees.");

            showForm(req, resp, course);

        } catch (SQLIntegrityConstraintViolationException e) {

            req.setAttribute("error",
                    "Course violates a database constraint. Check the course details.");

            showForm(req, resp, course);

        } catch (Exception e) {
            throw new ServletException("Unable to save course.", e);
        }
    }

    // Display Course Form
    private void showForm(HttpServletRequest req,
                          HttpServletResponse resp,
                          Course course)
            throws ServletException, IOException {

        try {
            req.setAttribute("course", course);
            req.setAttribute("categories", dao.getCategories());

            req.getRequestDispatcher(
                    "/WEB-INF/views/course-form.jsp"
            ).forward(req, resp);

        } catch (Exception e) {
            throw new ServletException(
                    "Unable to load course form.", e
            );
        }
    }

    // Read and Validate Course Details
    private void read(HttpServletRequest req, Course c) {

        String name = text(req, "courseName");
        String description = text(req, "description");
        String category = text(req, "categoryId");
        String duration = text(req, "durationMonths");
        String fees = text(req, "fees");

        if (name.isEmpty() || description.isEmpty()
                || category.isEmpty()
                || duration.isEmpty() || fees.isEmpty()) {
            throw new IllegalArgumentException("All fields are required.");
        }

        c.setCourseName(name);
        c.setDescription(description);

        c.setCategoryId(Integer.valueOf(category));
        c.setDurationMonths(Integer.parseInt(duration));
        c.setFees(new BigDecimal(fees));

        c.setAvailable(
                req.getParameter("available") != null
        );

        if (name.length() < 2
                || c.getDurationMonths() <= 0
                || c.getFees().signum() < 0
                || c.getCategoryId() <= 0) {

            throw new IllegalArgumentException("Invalid course details.");
        }
    }

    // Get Request Parameter
    private String text(HttpServletRequest req, String key) {
        String value = req.getParameter(key);
        return value == null ? "" : value.trim();
    }
}
