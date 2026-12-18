
package com.demo.service;

import java.sql.SQLException;
import java.util.List;

import com.demo.dao.CourseDAO;
import com.demo.model.Course;

public class CourseService {

    private CourseDAO courseDAO;

    public CourseService() {
        courseDAO = new CourseDAO();
    }

    // Display all courses and search courses
    public List<Course> findAll(String search)
            throws SQLException {

        return courseDAO.findAll(
            search == null ? "" : search.trim()
        );
    }

    // Find course by ID
    public Course findById(int id)
            throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException(
                "Invalid course ID."
            );
        }

        return courseDAO.findById(id);
    }

    // Add course
    public void save(Course course)
            throws SQLException {

        validateCourse(course);

        courseDAO.save(course);
    }

    // Update course
    public void update(Course course)
            throws SQLException {

        if (course == null || course.getCourseId() <= 0) {
            throw new IllegalArgumentException(
                "Invalid course details."
            );
        }

        validateCourse(course);

        courseDAO.update(course);
    }

    // Delete course
    public void delete(int id)
            throws SQLException {

        if (id <= 0) {
            throw new IllegalArgumentException(
                "Invalid course ID."
            );
        }

        courseDAO.delete(id);
    }

    // Get categories
    public List<String[]> getCategories()
            throws SQLException {

        return courseDAO.getCategories();
    }

    // Dashboard statistics
    public String[] getStats()
            throws SQLException {

        return courseDAO.stats();
    }

    // Course validation
    private void validateCourse(Course course) {

        if (course == null) {
            throw new IllegalArgumentException(
                "Course details are required."
            );
        }

        if (course.getCourseName() == null ||
            course.getCourseName().trim().length() < 2) {

            throw new IllegalArgumentException(
                "Course name must contain at least 2 characters."
            );
        }

        if (course.getDurationMonths() <= 0) {
            throw new IllegalArgumentException(
                "Duration must be greater than zero."
            );
        }

        if (course.getFees() == null ||
            course.getFees().signum() < 0) {

            throw new IllegalArgumentException(
                "Course fees cannot be negative."
            );
        }

        course.setCourseName(
            course.getCourseName().trim()
        );
    }
}
