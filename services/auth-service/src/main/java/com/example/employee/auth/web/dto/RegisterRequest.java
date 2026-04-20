package com.example.employee.auth.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank @Email @Size(max = 320) String email,
        @NotBlank
        @Size(min = 8, max = 128)
        @Pattern(
                regexp = "^(?=.*[A-Za-z])(?=.*\\d).{8,128}$",
                message = "password must be 8–128 characters and include at least one letter and one digit"
        )
        String password,
        @NotBlank @Size(max = 255) String fullName
) {
}
