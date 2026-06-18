package com.student;

import java.sql.*;

/**
 * StudentDao - Data Access Object for all student CRUD operations.
 *
 * Uses PreparedStatement for all SQL queries (safe against SQL injection).
 */
public class StudentDao {

    // ──────────────────────────────────────────────────────────────────────────
    // CREATE
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Inserts a new student into the database.
     *
     * @param student Student object with fullName, email, address, phoneNumber
     * @return the generated id if successful, -1 otherwise
     */
    public int addStudent(Student student) {
        String sql = "INSERT INTO students (full_name, email, address, phone_number) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, student.getFullName());
            pstmt.setString(2, student.getEmail());
            pstmt.setString(3, student.getAddress());
            pstmt.setString(4, student.getPhoneNumber());

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                // Retrieve the auto-generated id
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int generatedId = generatedKeys.getInt(1);
                        System.out.println("✅ Student added successfully! Assigned ID: " + generatedId);
                        return generatedId;
                    }
                }
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("❌ Insert failed: Email already exists — " + student.getEmail());
        } catch (SQLException e) {
            System.err.println("❌ Insert failed: " + e.getMessage());
        }
        return -1;
    }

    // ──────────────────────────────────────────────────────────────────────────
    // READ
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Fetches a single student by their ID.
     *
     * @param id the student's primary key
     * @return Student object if found, null otherwise
     */
    public Student getStudentById(int id) {
        String sql = "SELECT * FROM students WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Student student = new Student(
                            rs.getInt("id"),
                            rs.getString("full_name"),
                            rs.getString("email"),
                            rs.getString("address"),
                            rs.getString("phone_number"),
                            rs.getTimestamp("created_at")
                    );
                    System.out.println("✅ Student found:");
                    System.out.println(student);
                    return student;
                } else {
                    System.out.println("⚠️  No student found with ID: " + id);
                }
            }

        } catch (SQLException e) {
            System.err.println("❌ Fetch failed: " + e.getMessage());
        }
        return null;
    }

    // ──────────────────────────────────────────────────────────────────────────
    // UPDATE  (Bonus Task)
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Updates an existing student's details by ID.
     *
     * @param id      the student's ID to update
     * @param student Student object containing updated values
     * @return true if update succeeded
     */
    public boolean updateStudent(int id, Student student) {
        String sql = "UPDATE students SET full_name = ?, email = ?, address = ?, phone_number = ? "
                + "WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, student.getFullName());
            pstmt.setString(2, student.getEmail());
            pstmt.setString(3, student.getAddress());
            pstmt.setString(4, student.getPhoneNumber());
            pstmt.setInt(5, id);

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("✅ Student with ID " + id + " updated successfully!");
                return true;
            } else {
                System.out.println("⚠️  No student found with ID: " + id);
            }

        } catch (SQLIntegrityConstraintViolationException e) {
            System.err.println("❌ Update failed: Email already in use — " + student.getEmail());
        } catch (SQLException e) {
            System.err.println("❌ Update failed: " + e.getMessage());
        }
        return false;
    }

    // ──────────────────────────────────────────────────────────────────────────
    // DELETE
    // ──────────────────────────────────────────────────────────────────────────

    /**
     * Deletes a student from the database by their ID.
     *
     * @param id the student's primary key
     * @return true if deletion succeeded
     */
    public boolean deleteStudent(int id) {
        String sql = "DELETE FROM students WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);

            int rowsAffected = pstmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("✅ Student with ID " + id + " deleted successfully!");
                return true;
            } else {
                System.out.println("⚠️  No student found with ID: " + id);
            }

        } catch (SQLException e) {
            System.err.println("❌ Delete failed: " + e.getMessage());
        }
        return false;
    }
}