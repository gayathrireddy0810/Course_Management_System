
package com.demo.service;

import java.sql.SQLException;

import com.demo.dao.AdminDAO;
import com.demo.util.PasswordUtil;

public class AdminService {

    private AdminDAO adminDAO;

    public AdminService() {
        adminDAO = new AdminDAO();
    }

    // Register new USER
    public boolean registerAdmin(String username,
                                 String email,
                                 String password)
            throws SQLException {

        if (username == null ||
            username.trim().length() < 3 ||
            username.trim().length() > 50) {
            throw new IllegalArgumentException(
                "Username must contain 3 to 50 characters."
            );
        }

        if (email == null ||
            !email.trim().matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException(
                "Please enter a valid email address."
            );
        }

        if (password == null || password.length() < 8) {
            throw new IllegalArgumentException(
                "Password must contain at least 8 characters."
            );
        }

        username = username.trim();
        email = email.trim();

        if (adminDAO.isUsernameExists(username)) {
            throw new IllegalArgumentException(
                "Username already exists."
            );
        }

        if (adminDAO.isEmailExists(email)) {
            throw new IllegalArgumentException(
                "Email already exists."
            );
        }

        String passwordHash = PasswordUtil.sha256(password);

        return adminDAO.registerAdmin(
            username, email, passwordHash
        );
    }

    // Login and retrieve role
    public String loginAdmin(String username, String password)
            throws SQLException {

        if (username == null || username.trim().isEmpty() ||
            password == null || password.isEmpty()) {
            return null;
        }

        return adminDAO.authenticate(
            username.trim(), password
        );
    }

    public boolean isUsernameExists(String username)
            throws SQLException {
        return adminDAO.isUsernameExists(username);
    }

    public boolean isEmailExists(String email)
            throws SQLException {
        return adminDAO.isEmailExists(email);
    }
}
