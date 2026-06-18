package com.student.repository;

/**
 * StudentRepository combines StudentReader and StudentWriter.
 *
 * OCP: The system is open for extension — new repository types (e.g., FileStudentRepository,
 *      DatabaseStudentRepository) can be added WITHOUT modifying existing code.
 *
 * LSP: Any class implementing this interface can substitute another implementation
 *      (e.g., InMemoryStudentRepository can be replaced by DatabaseStudentRepository).
 */
public interface StudentRepository extends StudentReader, StudentWriter {
    // Combines focused reader and writer interfaces.
    // No additional methods needed — all behaviour is inherited from the two interfaces.
}
