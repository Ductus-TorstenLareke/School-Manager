package se.ductus.course.dto;

public record Course (
        Long id,
        String name,
        boolean isRequired
) {}
