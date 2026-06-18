package model;

/**
 * Model class representing a Student entity.
 * Maps directly to a row in the 'students' table.
 */
public class Student {

    private int studentId;
    private String studentName;
    private String email;
    private String course;
    private double marks;

    public Student() {
    }

    public Student(int studentId, String studentName, String email, String course, double marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.email = email;
        this.course = course;
        this.marks = marks;
    }

    // ---------- Getters ----------
    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getEmail() {
        return email;
    }

    public String getCourse() {
        return course;
    }

    public double getMarks() {
        return marks;
    }

    // ---------- Setters ----------
    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %-5d | Name: %-20s | Email: %-25s | Course: %-18s | Marks: %.2f",
                studentId, studentName, email, course, marks);
    }
}
