package se.ductus.course.dto;

public record Course(
        int id,
        String name,
        int coursePoints,
        boolean isRequired
) {}
