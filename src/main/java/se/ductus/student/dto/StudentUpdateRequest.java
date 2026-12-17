package se.ductus.student.dto;

public record StudentUpdateRequest(
        Long id,
        String name,
        boolean isActive
) {}
