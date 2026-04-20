package com.example.employee.auth.web.dto;

public record AuthResponse(
        String accessToken,
        String tokenType,
        long expiresInSeconds
) {
    public static AuthResponse bearer(String jwt, long expiresInSeconds) {
        return new AuthResponse(jwt, "Bearer", expiresInSeconds);
    }
}
