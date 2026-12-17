package se.ductus.student.dto;

public record StudentCreateRequest(
        String name,
        boolean isActive
) {}
