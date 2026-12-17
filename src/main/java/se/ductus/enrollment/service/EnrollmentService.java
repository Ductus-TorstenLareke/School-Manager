package se.ductus.enrollment.service;

import jakarta.enterprise.context.ApplicationScoped;
import se.ductus.enrollment.dto.Enrollment;
import se.ductus.enrollment.entity.EnrollmentEntity;
import se.ductus.enrollment.repository.EnrollmentRepository;

import java.util.List;

@ApplicationScoped
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    public EnrollmentService(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    // Get all enrollments
    public List<Enrollment> getEnrollments() {
        return enrollmentRepository.listAll()
                .stream()
                .map(EnrollmentEntity::toDto)
                .toList();
    }

    // Search all enrollments with optional filters; grade, passing etc.

    // Get all enrollments for a specific student
    public List<Enrollment> getStudentEnrollments(Long studentId) {
        return enrollmentRepository.find("student.id", studentId)
                .list()
                .stream()
                .map(EnrollmentEntity::toDto)
                .toList();
    }

    // Get all students enrolled for a course

    // Register a student on a course

    // Update a students grade on a course

    // Remove a student from a course
}
