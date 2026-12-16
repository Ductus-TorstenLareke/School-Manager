package se.ductus.student.dto;

public record Student(
        Long id,
        String name,
        boolean isActive
) {}
