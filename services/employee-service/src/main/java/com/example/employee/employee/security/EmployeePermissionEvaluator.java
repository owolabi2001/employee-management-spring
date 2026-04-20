package com.example.employee.employee.security;

import com.example.employee.employee.domain.EmployeeRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component("employeeSecurity")
public class EmployeePermissionEvaluator {

    private final EmployeeRepository employees;

    public EmployeePermissionEvaluator(EmployeeRepository employees) {
        this.employees = employees;
    }

    public boolean canReadEmployee(UUID id, Authentication authentication) {
        if (authentication == null || !(authentication.getPrincipal() instanceof Jwt jwt)) {
            return false;
        }
        String email = jwt.getClaimAsString("email");
        if (email == null) {
            return false;
        }
        return employees.findById(id)
                .map(e -> e.getEmail().equalsIgnoreCase(email))
                .orElse(false);
    }
}
