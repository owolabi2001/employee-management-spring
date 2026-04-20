package com.example.employee.employee.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CreateEmployeeRequest(
        @NotBlank @Email @Size(max = 320) String email,
        @NotBlank @Size(max = 255) String fullName,
        @Size(max = 120) String department,
        @NotNull @Positive BigDecimal salaryAmount,
        @NotBlank @Size(min = 3, max = 3) String salaryCurrency
) {
}
