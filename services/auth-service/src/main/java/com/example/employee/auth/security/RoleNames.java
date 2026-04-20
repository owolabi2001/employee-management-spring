package com.example.employee.auth.security;

/**
 * DRY: role constants used in JWT claims and {@code @PreAuthorize} on other services.
 */
public final class RoleNames {

    public static final String ADMIN = "ADMIN";
    public static final String HR = "HR";
    public static final String EMPLOYEE = "EMPLOYEE";

    public static final String ROLE_ADMIN = "ROLE_" + ADMIN;
    public static final String ROLE_HR = "ROLE_" + HR;
    public static final String ROLE_EMPLOYEE = "ROLE_" + EMPLOYEE;

    private RoleNames() {
    }
}
