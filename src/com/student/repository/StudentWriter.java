package com.student.repository;

import com.student.model.Student;

/**
 * ISP: StudentWriter is a small, focused interface for write-only operations.
 * Classes that only need to write data implement only this interface.
 */
public interface StudentWriter {
    void save(Student student);
    boolean update(int id, Student updatedStudent);
    boolean delete(int id);
}
