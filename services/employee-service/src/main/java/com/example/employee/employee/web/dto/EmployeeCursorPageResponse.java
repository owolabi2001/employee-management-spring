package com.example.employee.employee.web.dto;

import java.util.List;

/**
 * Keyset (cursor) pagination — stable under inserts; use {@code nextCursor} for the following page.
 */
public record EmployeeCursorPageResponse(
        List<EmployeeResponse> content,
        String nextCursor,
        boolean hasNext,
        int limit
) {
}
