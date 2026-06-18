package com.student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DatabaseConnection - Utility class for obtaining a PostgreSQL connection.
 *
 * In the Maven version, the JDBC driver is declared in pom.xml so
 * Class.forName() is NOT required (driver auto-registers via ServiceLoader).
 */
public class DatabaseConnection {

    // ── Connection settings ──────────────────────────────────────────────────
    private static final String DB_URL      = "jdbc:postgresql://localhost:5432/student_management";
    private static final String DB_USER     = "postgres";       // your PostgreSQL username
    private static final String DB_PASSWORD = "your_password";  // your PostgreSQL password
    // ────────────────────────────────────────────────────────────────────────

    public static Connection getConnection() throws SQLException {
        // No Class.forName() needed — Maven dependency handles driver registration
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    /** Run this main to verify your connection works before running the full app. */
    public static void main(String[] args) {
        System.out.println("Testing database connection...");
        try (Connection conn = getConnection()) {
            System.out.println("✅ Connected to PostgreSQL successfully!");
            System.out.println("   DB: " + conn.getMetaData().getDatabaseProductName()
                    + " " + conn.getMetaData().getDatabaseProductVersion());
        } catch (SQLException e) {
            System.err.println("❌ Connection failed: " + e.getMessage());
            System.err.println("   Check your DB_URL, DB_USER, and DB_PASSWORD in DatabaseConnection.java");
        }
    }
}