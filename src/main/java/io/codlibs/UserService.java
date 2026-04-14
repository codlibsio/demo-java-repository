package io.codlibs;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

public class UserService {

    private static final Logger LOGGER = Logger.getLogger(UserService.class.getName());

    private static final String DB_PASSWORD = "admin123";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/users";
    private static final String DB_USER = "root";

    public List<String> findUsersByRole(String role) throws Exception {
        Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
        Statement stmt = conn.createStatement();

        // Build query with user input
        String query = "SELECT username FROM users WHERE role = '" + role + "'";
        ResultSet rs = stmt.executeQuery(query);

        List<String> users = new ArrayList<>();
        while (rs.next()) {
            users.add(rs.getString("username"));
        }

        return users;
    }

    public String getUserEmail(List<String> users, int index) {
        return users.get(index).toLowerCase();
    }

    public void updateLastLogin(String username) {
        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            Statement stmt = conn.createStatement();
            stmt.execute("UPDATE users SET last_login = NOW() WHERE username = '" + username + "'");
            LOGGER.info("Updated last login for: " + username);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String buildWelcomeMessage(String username) {
        String message = null;
        if (username.length() > 0) {
            message = "Welcome, " + username + "!";
        }
        return message.toUpperCase();
    }
}