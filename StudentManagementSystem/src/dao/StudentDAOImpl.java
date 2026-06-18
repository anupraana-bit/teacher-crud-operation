package dao;

import model.Student;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * JDBC implementation of StudentDAO.
 * Uses try-with-resources so every Connection / PreparedStatement / ResultSet
 * is closed automatically, and PreparedStatement everywhere to avoid SQL injection.
 */
public class StudentDAOImpl implements StudentDAO {

    private static final String INSERT_SQL =
            "INSERT INTO students (student_id, student_name, email, course, marks) VALUES (?, ?, ?, ?, ?)";

    private static final String SELECT_ALL_SQL =
            "SELECT student_id, student_name, email, course, marks FROM students ORDER BY student_id";

    private static final String SELECT_BY_ID_SQL =
            "SELECT student_id, student_name, email, course, marks FROM students WHERE student_id = ?";

    private static final String UPDATE_SQL =
            "UPDATE students SET student_name = ?, email = ?, course = ?, marks = ? WHERE student_id = ?";

    private static final String DELETE_SQL =
            "DELETE FROM students WHERE student_id = ?";

    private static final String EXISTS_SQL =
            "SELECT 1 FROM students WHERE student_id = ?";

    private static final String SELECT_SORTED_BY_MARKS_SQL =
            "SELECT student_id, student_name, email, course, marks FROM students ORDER BY marks DESC";

    private static final String SELECT_TOPPER_SQL =
            "SELECT student_id, student_name, email, course, marks FROM students ORDER BY marks DESC LIMIT 1";

    @Override
    public void addStudent(Student student) throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(INSERT_SQL)) {

            ps.setInt(1, student.getStudentId());
            ps.setString(2, student.getStudentName());
            ps.setString(3, student.getEmail());
            ps.setString(4, student.getCourse());
            ps.setDouble(5, student.getMarks());

            ps.executeUpdate();
        }
    }

    @Override
    public List<Student> getAllStudents() throws SQLException {
        List<Student> students = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_ALL_SQL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                students.add(mapRow(rs));
            }
        }
        return students;
    }

    @Override
    public Student getStudentById(int id) throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_BY_ID_SQL)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null; // not found
    }

    @Override
    public boolean updateStudent(Student student) throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(UPDATE_SQL)) {

            ps.setString(1, student.getStudentName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getCourse());
            ps.setDouble(4, student.getMarks());
            ps.setInt(5, student.getStudentId());

            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        }
    }

    @Override
    public boolean deleteStudent(int id) throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(DELETE_SQL)) {

            ps.setInt(1, id);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        }
    }

    @Override
    public boolean isStudentIdExists(int id) throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(EXISTS_SQL)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    @Override
    public List<Student> getStudentsSortedByMarksDesc() throws SQLException {
        List<Student> students = new ArrayList<>();

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_SORTED_BY_MARKS_SQL);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                students.add(mapRow(rs));
            }
        }
        return students;
    }

    @Override
    public Student getTopperStudent() throws SQLException {
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(SELECT_TOPPER_SQL);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return mapRow(rs);
            }
        }
        return null;
    }

    /** Maps the current row of a ResultSet to a Student object. */
    private Student mapRow(ResultSet rs) throws SQLException {
        return new Student(
                rs.getInt("student_id"),
                rs.getString("student_name"),
                rs.getString("email"),
                rs.getString("course"),
                rs.getDouble("marks")
        );
    }
}
