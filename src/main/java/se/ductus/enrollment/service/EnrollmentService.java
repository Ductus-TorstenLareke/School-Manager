package se.ductus.enrollment.service;

import jakarta.enterprise.context.ApplicationScoped;
import se.ductus.enrollment.repository.EnrollmentRepository;

@ApplicationScoped
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    public EnrollmentService(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    // Get all enrollments

    // Search all enrollments with optional filters; grade, passing etc.

    // Get all enrollments for a specific student

    // Get all students enrolled for a course

    // Register a student on a course

    // Update a students grade on a course

    // Remove a student from a course
}
