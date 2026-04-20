package com.example.employee.events;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.time.Instant;
import java.util.UUID;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record EmployeeLifecycleEvent(
        String eventId,
        EmployeeEventType type,
        UUID employeeId,
        String email,
        String fullName,
        Instant occurredAt
) {
    public static EmployeeLifecycleEvent of(EmployeeEventType type, UUID employeeId, String email, String fullName) {
        return new EmployeeLifecycleEvent(
                UUID.randomUUID().toString(),
                type,
                employeeId,
                email,
                fullName,
                Instant.now()
        );
    }
}
