package com.example.employee.employee.pagination;

import java.time.Instant;
import java.util.UUID;

/**
 * Stable keyset anchor: sort order is {@code createdAt DESC, id DESC}.
 */
public record EmployeeCursorAnchor(Instant createdAt, UUID id) {
}
