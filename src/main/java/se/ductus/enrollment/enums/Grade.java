package se.ductus.enrollment.enums;

/// The grade a student is given after finishing a course.
public enum Grade {
    A,
    B,
    C,
    D,
    E,
    F,    // Failed
    NONE; // Not enough to be graded

    /// Validate that grade is enough to pass the course.
    public boolean isPassing() {
        return this != F && this != NONE;
    }
}