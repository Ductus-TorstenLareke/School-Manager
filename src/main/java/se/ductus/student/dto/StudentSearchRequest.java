package se.ductus.student.dto;

import se.ductus.student.enums.StudentSortField;

public record StudentSearchRequest(
        // Values are optional, empty/null are treated as unfiltered.
        String name,
        Boolean isActive,
        StudentSortField sortBy
) {}
