package com.example.employee.employee.pagination;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

public final class EmployeeCursorCodec {

    private static final ObjectMapper MAPPER = new ObjectMapper().registerModule(new JavaTimeModule());

    private EmployeeCursorCodec() {
    }

    public static String encode(EmployeeCursorAnchor anchor) {
        try {
            byte[] json = MAPPER.writeValueAsBytes(anchor);
            return Base64.getUrlEncoder().withoutPadding().encodeToString(json);
        } catch (Exception e) {
            throw new IllegalStateException("Failed to encode cursor", e);
        }
    }

    public static EmployeeCursorAnchor decode(String cursor) {
        if (cursor == null || cursor.isBlank()) {
            return null;
        }
        try {
            byte[] json = Base64.getUrlDecoder().decode(cursor.getBytes(StandardCharsets.UTF_8));
            return MAPPER.readValue(json, EmployeeCursorAnchor.class);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid cursor token", e);
        }
    }
}
