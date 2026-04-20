package com.example.employee.currency.web.error;

import java.util.List;

public record ApiValidationErrorResponse(
        String title,
        int status,
        List<FieldMessage> violations
) {
    public record FieldMessage(String field, String message) {
    }
}
