package com.student.repository;

import com.student.model.Student;
import java.util.List;

/**
 * ISP: StudentReader is a small, focused interface for read-only operations.
 * Classes that only need to read data implement only this interface.
 */
public interface StudentReader {
    Student findById(int id);
    List<Student> findAll();
}
