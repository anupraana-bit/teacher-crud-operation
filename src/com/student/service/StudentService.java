package com.student.service;

import com.student.model.Student;
import com.student.repository.StudentRepository;
import java.util.List;

/**
 * StudentService — contains all business logic for the student system.
 *
 * SRP : One responsibility — business logic (validation, ID generation, coordination).
 * DIP : Depends on the StudentRepository *abstraction*, not on any concrete class.
 *       The concrete implementation is injected via constructor (constructor injection).
 */
public class StudentService {

    private final StudentRepository repository;
    private int nextId = 1;

    /**
     * DIP — Constructor Injection:
     * The high-level module (StudentService) receives its dependency (StudentRepository)
     * from the outside, so it never couples to a concrete implementation.
     */
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // ──────────────────────────── Business Operations ────────────────────────────

    public void addStudent(String name, int age, String course, double gpa) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name cannot be empty.");
        }
        if (age <= 0 || age > 120) {
            throw new IllegalArgumentException("Age must be between 1 and 120.");
        }
        if (gpa < 0.0 || gpa > 4.0) {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0.");
        }
        Student student = new Student(nextId++, name.trim(), age, course.trim(), gpa);
        repository.save(student);
        System.out.println("\n  ✔  Student added successfully with ID " + student.getId() + ".");
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student searchById(int id) {
        return repository.findById(id);
    }

    public boolean updateStudent(int id, String name, int age, String course, double gpa) {
        Student placeholder = new Student(id, name, age, course, gpa);
        boolean updated = repository.update(id, placeholder);
        if (updated) {
            System.out.println("\n  ✔  Student ID " + id + " updated successfully.");
        } else {
            System.out.println("\n  ✘  Student with ID " + id + " not found.");
        }
        return updated;
    }

    public boolean deleteStudent(int id) {
        boolean deleted = repository.delete(id);
        if (deleted) {
            System.out.println("\n  ✔  Student ID " + id + " deleted successfully.");
        } else {
            System.out.println("\n  ✘  Student with ID " + id + " not found.");
        }
        return deleted;
    }
}
