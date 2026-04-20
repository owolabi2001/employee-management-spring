package com.example.employee.employee.web.dto;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record UpdateEmployeeRequest(
        @NotBlank @Email @Size(max = 320) String email,
        @NotBlank @Size(max = 255) String fullName,
        @Size(max = 120) String department,
        @NotNull
        @Positive
        @Digits(integer = 15, fraction = 4, message = "salaryAmount must fit numeric(19,4)")
        BigDecimal salaryAmount,
        @NotBlank
        @Pattern(
                regexp = "^[A-Za-z]{3}$",
                message = "salaryCurrency must be a 3-letter ISO 4217 code (e.g. USD, NGN)"
        )
        String salaryCurrency
) {
}
