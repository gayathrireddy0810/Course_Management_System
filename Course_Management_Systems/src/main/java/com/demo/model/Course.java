
package com.demo.model;

import java.math.BigDecimal;

public class Course {

    private int courseId;
    private int durationMonths;

    private Integer categoryId;

    private String courseName;
    private String categoryName;
    private String description;

    private BigDecimal fees;

    private boolean available = true;

    // Default Constructor
    public Course() {
    }

    // Parameterized Constructor
    public Course(String courseName, int durationMonths,
                  BigDecimal fees, String description) {

        this.courseName = courseName;
        this.durationMonths = durationMonths;
        this.fees = fees;
        this.description = description;
    }

    // Getters and Setters

    public int getCourseId() {
        return courseId;
    }

    public void setCourseId(int courseId) {
        this.courseId = courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public void setDurationMonths(int durationMonths) {
        this.durationMonths = durationMonths;
    }

    public BigDecimal getFees() {
        return fees;
    }

    public void setFees(BigDecimal fees) {
        this.fees = fees;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}
