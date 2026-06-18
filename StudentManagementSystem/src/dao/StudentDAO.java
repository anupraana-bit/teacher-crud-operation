package dao;

import model.Student;

import java.sql.SQLException;
import java.util.List;

/**
 * Data Access Object contract for Student persistence operations.
 * All methods declare SQLException so the calling (Controller) layer
 * can decide how to handle / report database errors.
 */
public interface StudentDAO {

    void addStudent(Student student) throws SQLException;

    List<Student> getAllStudents() throws SQLException;

    Student getStudentById(int id) throws SQLException;

    boolean updateStudent(Student student) throws SQLException;

    boolean deleteStudent(int id) throws SQLException;

    boolean isStudentIdExists(int id) throws SQLException;

    // ---- Bonus feature support ----

    /** Returns all students ordered by marks (descending). */
    List<Student> getStudentsSortedByMarksDesc() throws SQLException;

    /** Returns the single student with the highest marks, or null if table is empty. */
    Student getTopperStudent() throws SQLException;
}
