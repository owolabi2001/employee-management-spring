package com.example.employee.employee.web.dto;

import java.util.List;

/**
 * Offset / page-based pagination (Spring Data {@code Page}).
 */
public record EmployeeOffsetPageResponse(
        List<EmployeeResponse> content,
        long totalElements,
        int totalPages,
        int number,
        int size,
        boolean first,
        boolean last
) {
}
