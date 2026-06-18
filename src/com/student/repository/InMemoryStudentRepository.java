package com.student.repository;

import com.student.model.Student;
import java.util.ArrayList;
import java.util.List;

/**
 * InMemoryStudentRepository — concrete implementation of StudentRepository.
 *
 * SRP : This class has one responsibility — managing in-memory data storage.
 * LSP : Can be swapped with any other StudentRepository implementation transparently.
 * OCP : Existing code never needs to change; swap this class for a DB version any time.
 */
public class InMemoryStudentRepository implements StudentRepository {

    private final List<Student> students = new ArrayList<>();

    // ──────────────────────────── StudentWriter ────────────────────────────

    @Override
    public void save(Student student) {
        students.add(student);
    }

    @Override
    public boolean update(int id, Student updatedStudent) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                students.get(i).setName(updatedStudent.getName());
                students.get(i).setAge(updatedStudent.getAge());
                students.get(i).setCourse(updatedStudent.getCourse());
                students.get(i).setGpa(updatedStudent.getGpa());
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean delete(int id) {
        return students.removeIf(s -> s.getId() == id);
    }

    // ──────────────────────────── StudentReader ────────────────────────────

    @Override
    public Student findById(int id) {
        return students.stream()
                .filter(s -> s.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students); // defensive copy
    }
}
