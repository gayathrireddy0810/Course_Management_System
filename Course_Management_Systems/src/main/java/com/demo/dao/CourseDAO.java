
package com.demo.dao;

import com.demo.model.Course;
import com.demo.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;

import java.util.ArrayList;
import java.util.List;

public class CourseDAO {

    // Convert ResultSet row into Course object
    private Course mapCourse(ResultSet rs) throws SQLException {

        Course course = new Course();

        course.setCourseId(rs.getInt("course_id"));
        course.setCourseName(rs.getString("course_name"));

        int categoryId = rs.getInt("category_id");

        if (rs.wasNull()) {
            course.setCategoryId(null);
        } else {
            course.setCategoryId(categoryId);
        }

        course.setCategoryName(rs.getString("category_name"));

        course.setDurationMonths(
                rs.getInt("duration_months")
        );

        course.setFees(rs.getBigDecimal("fees"));

        course.setDescription(
                rs.getString("description")
        );

        course.setAvailable(
                rs.getBoolean("available")
        );

        return course;
    }


    // 1. Find all courses with optional search
    public List<Course> findAll(String search)
            throws SQLException {

        List<Course> courses = new ArrayList<>();

        String sql =
            "SELECT c.course_id, c.course_name, " +
            "c.category_id, c.duration_months, " +
            "c.fees, c.description, c.available, " +
            "k.category_name " +
            "FROM courses c " +
            "LEFT JOIN categories k " +
            "ON c.category_id = k.category_id " +
            "WHERE c.course_name LIKE ? " +
            "OR k.category_name LIKE ? " +
            "OR c.description LIKE ? " +
            "ORDER BY c.course_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String keyword = "%" +
                    (search == null ? "" : search.trim()) + "%";

            ps.setString(1, keyword);
            ps.setString(2, keyword);
            ps.setString(3, keyword);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    courses.add(mapCourse(rs));
                }
            }
        }

        return courses;
    }


    // 2. Find course by ID
    public Course findById(int id) throws SQLException {

        String sql =
            "SELECT c.course_id, c.course_name, " +
            "c.category_id, c.duration_months, " +
            "c.fees, c.description, c.available, " +
            "k.category_name " +
            "FROM courses c " +
            "LEFT JOIN categories k " +
            "ON c.category_id = k.category_id " +
            "WHERE c.course_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return mapCourse(rs);
                }
            }
        }

        return null;
    }


    // 3. Save new course
    public boolean save(Course course) throws SQLException {

        String sql =
            "INSERT INTO courses " +
            "(course_name, category_id, duration, " +
            "duration_months, fees, description, available) " +
            "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, course.getCourseName());

            if (course.getCategoryId() == null) {
                ps.setNull(2, Types.INTEGER);
            } else {
                ps.setInt(2, course.getCategoryId());
            }

            // Existing required duration column
            ps.setString(
                3,
                course.getDurationMonths() + " Months"
            );

            // New numeric duration column
            ps.setInt(4, course.getDurationMonths());

            ps.setBigDecimal(5, course.getFees());
            ps.setString(6, course.getDescription());
            ps.setBoolean(7, course.isAvailable());

            return ps.executeUpdate() > 0;
        }
    }


    // 4. Update existing course
    public boolean update(Course course) throws SQLException {

        String sql =
            "UPDATE courses SET " +
            "course_name = ?, " +
            "category_id = ?, " +
            "duration = ?, " +
            "duration_months = ?, " +
            "fees = ?, " +
            "description = ?, " +
            "available = ? " +
            "WHERE course_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, course.getCourseName());

            if (course.getCategoryId() == null) {
                ps.setNull(2, Types.INTEGER);
            } else {
                ps.setInt(2, course.getCategoryId());
            }

            ps.setString(
                3,
                course.getDurationMonths() + " Months"
            );

            ps.setInt(4, course.getDurationMonths());
            ps.setBigDecimal(5, course.getFees());
            ps.setString(6, course.getDescription());
            ps.setBoolean(7, course.isAvailable());
            ps.setInt(8, course.getCourseId());

            return ps.executeUpdate() > 0;
        }
    }


    // 5. Delete course
    public boolean delete(int id) throws SQLException {

        String sql =
            "DELETE FROM courses WHERE course_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }


    // 6. Get all course categories
    public List<String[]> getCategories()
            throws SQLException {

        List<String[]> categories = new ArrayList<>();

        String sql =
            "SELECT category_id, category_name " +
            "FROM categories ORDER BY category_name";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String[] category = {
                    String.valueOf(rs.getInt("category_id")),
                    rs.getString("category_name")
                };

                categories.add(category);
            }
        }

        return categories;
    }


    // 7. Dashboard statistics
    // Index 0 = Total
    // Index 1 = Available
    // Index 2 = Unavailable
    // Index 3 = Average fees
    public String[] stats() throws SQLException {

        String[] stats = new String[4];

        String sql =
            "SELECT " +
            "COUNT(*) AS total_courses, " +
            "COALESCE(SUM(CASE WHEN available = TRUE " +
            "THEN 1 ELSE 0 END), 0) AS available_courses, " +
            "COALESCE(SUM(CASE WHEN available = FALSE " +
            "THEN 1 ELSE 0 END), 0) AS unavailable_courses, " +
            "COALESCE(AVG(fees), 0) AS average_fees " +
            "FROM courses";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {

                stats[0] = String.valueOf(
                    rs.getInt("total_courses")
                );

                stats[1] = String.valueOf(
                    rs.getInt("available_courses")
                );

                stats[2] = String.valueOf(
                    rs.getInt("unavailable_courses")
                );

                stats[3] = String.format(
                    java.util.Locale.US,
                    "%.2f",
                    rs.getDouble("average_fees")
                );
            }
        }

        return stats;
    }


    // 8. Get only available courses for User Dashboard
    public List<Course> getAvailableCourses()
            throws SQLException {

        List<Course> courses = new ArrayList<>();

        String sql =
            "SELECT c.course_id, c.course_name, " +
            "c.category_id, c.duration_months, " +
            "c.fees, c.description, c.available, " +
            "k.category_name " +
            "FROM courses c " +
            "LEFT JOIN categories k " +
            "ON c.category_id = k.category_id " +
            "WHERE c.available = TRUE " +
            "ORDER BY c.course_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                courses.add(mapCourse(rs));
            }
        }

        return courses;
    }

}
