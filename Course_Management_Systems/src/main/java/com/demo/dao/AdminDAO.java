
package com.demo.dao;

import com.demo.util.DBConnection;
import com.demo.util.PasswordUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDAO {

    // Authenticate account and retrieve role
    public String authenticate(String username, String password)
            throws SQLException {

        String sql = "SELECT password_hash, role FROM admin WHERE username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    String storedHash = rs.getString("password_hash");
                    String role = rs.getString("role");

                    String enteredHash = PasswordUtil.sha256(password);

                    if (storedHash != null &&
                        storedHash.equalsIgnoreCase(enteredHash)) {
                        return role;
                    }
                }
            }
        }

        return null;
    }

    // Register new account as USER
    public boolean registerAdmin(String username,
                                 String email,
                                 String passwordHash)
            throws SQLException {

        String sql = "INSERT INTO admin " +
                     "(username, email, password_hash, role) " +
                     "VALUES (?, ?, ?, 'USER')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, email);
            ps.setString(3, passwordHash);

            return ps.executeUpdate() > 0;
        }
    }

    public boolean isUsernameExists(String username)
            throws SQLException {

        String sql = "SELECT admin_id FROM admin WHERE username = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public boolean isEmailExists(String email)
            throws SQLException {

        String sql = "SELECT admin_id FROM admin WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}
