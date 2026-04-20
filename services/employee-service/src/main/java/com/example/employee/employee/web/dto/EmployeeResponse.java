package com.example.employee.employee.web.dto;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record EmployeeResponse(
        UUID id,
        String email,
        String fullName,
        String department,
        BigDecimal salaryAmount,
        String salaryCurrency,
        BigDecimal salaryAmountNgn,
        Instant createdAt,
        Instant updatedAt
) {
}
