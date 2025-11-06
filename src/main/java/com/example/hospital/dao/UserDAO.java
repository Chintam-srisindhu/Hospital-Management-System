package com.example.hospital.dao;

import com.example.hospital.models.User;
import com.example.hospital.util.DBConnection;
import org.mindrot.jbcrypt.BCrypt;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    public User findByUsername(String username) {
        String sql = "SELECT id, username, password_hash, full_name, role FROM users WHERE username = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    User u = new User();
                    u.setId(rs.getInt("id"));
                    u.setUsername(rs.getString("username"));
                    u.setPasswordHash(rs.getString("password_hash"));
                    u.setFullName(rs.getString("full_name"));
                    u.setRole(rs.getString("role"));
                    System.out.println("✅ Found user: " + u.getUsername());
                    System.out.println("🔐 Password hash: " + u.getPasswordHash());

                    return u;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // verify password using bcrypt
    public boolean verifyPassword(String username, String passwordPlain) {
        User u = findByUsername(username);
        if (u == null) return false;
        String hash = u.getPasswordHash();
        try {
            System.out.println("🧩 Checking password for: " + username);
            System.out.println("👉 Entered password: " + passwordPlain);
            System.out.println("👉 Hashed from DB: " + hash);

            return BCrypt.checkpw(passwordPlain, hash);
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // create user (hash password)
    public boolean createUser(String username, String plainPassword, String fullName, String role) {
        String sql = "INSERT INTO users (username, password_hash, full_name, role) VALUES (?, ?, ?, ?)";
        String hashed = BCrypt.hashpw(plainPassword, BCrypt.gensalt(12));
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, hashed);
            ps.setString(3, fullName);
            ps.setString(4, role);
            return ps.executeUpdate() == 1;
        } catch (SQLException ex) {
            ex.printStackTrace();
            return false;
        }
    }
}

