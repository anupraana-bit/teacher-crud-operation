package controller;

import dao.StudentDAO;
import dao.StudentDAOImpl;
import model.Student;
import util.ValidationException;

import java.sql.SQLException;
import java.util.List;

/**
 * Controller layer: validates input coming from the View, enforces business
 * rules, and delegates persistence work to the DAO layer.
 */
public class StudentController {

    private final StudentDAO studentDAO = new StudentDAOImpl();

    public void addStudent(int id, String name, String email, String course, double marks)
            throws ValidationException, SQLException {

        validateName(name);
        validateEmail(email);
        validateMarks(marks);

        if (studentDAO.isStudentIdExists(id)) {
            throw new ValidationException("A student with ID " + id + " already exists.");
        }

        Student student = new Student(id, name, email, course, marks);
        studentDAO.addStudent(student);
    }

    public List<Student> viewAllStudents() throws SQLException {
        return studentDAO.getAllStudents();
    }

    public Student searchStudent(int id) throws SQLException {
        return studentDAO.getStudentById(id);
    }

    public boolean updateStudent(int id, String name, String email, String course, double marks)
            throws ValidationException, SQLException {

        validateName(name);
        validateEmail(email);
        validateMarks(marks);

        if (!studentDAO.isStudentIdExists(id)) {
            throw new ValidationException("No student found with ID " + id + ".");
        }

        Student student = new Student(id, name, email, course, marks);
        return studentDAO.updateStudent(student);
    }

    public boolean deleteStudent(int id) throws ValidationException, SQLException {
        if (!studentDAO.isStudentIdExists(id)) {
            throw new ValidationException("No student found with ID " + id + ".");
        }
        return studentDAO.deleteStudent(id);
    }

    // ---- Bonus features ----

    public List<Student> getStudentsSortedByMarks() throws SQLException {
        return studentDAO.getStudentsSortedByMarksDesc();
    }

    public Student getTopperStudent() throws SQLException {
        return studentDAO.getTopperStudent();
    }

    // ---- Validation helpers ----

    private void validateName(String name) throws ValidationException {
        if (name == null || name.trim().isEmpty()) {
            throw new ValidationException("Student name cannot be empty.");
        }
    }

    private void validateEmail(String email) throws ValidationException {
        if (email == null || !email.contains("@")) {
            throw new ValidationException("Email must contain '@'.");
        }
    }

    private void validateMarks(double marks) throws ValidationException {
        if (marks < 0 || marks > 100) {
            throw new ValidationException("Marks must be between 0 and 100.");
        }
    }
}
