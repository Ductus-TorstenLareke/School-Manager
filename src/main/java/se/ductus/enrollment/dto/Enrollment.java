package se.ductus.enrollment.dto;

import se.ductus.enrollment.enums.Grade;

public record Enrollment(
        Long id,
        Long studentId,
        Long courseId,
        Grade grade
) {}
