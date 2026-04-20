package com.example.employee.employee.service;

import com.example.employee.employee.domain.Employee;
import com.example.employee.employee.domain.EmployeeRepository;
import com.example.employee.employee.messaging.EmployeeEventPublisher;
import com.example.employee.employee.salary.SalaryNgnProjectionService;
import com.example.employee.employee.web.dto.CreateEmployeeRequest;
import com.example.employee.employee.web.dto.EmployeeResponse;
import com.example.employee.employee.web.dto.UpdateEmployeeRequest;
import com.example.employee.events.EmployeeEventType;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
public class EmployeeApplicationService {

    private final EmployeeRepository employees;
    private final SalaryNgnProjectionService salaryNgnProjectionService;
    private final EmployeeEventPublisher employeeEventPublisher;

    public EmployeeApplicationService(
            EmployeeRepository employees,
            SalaryNgnProjectionService salaryNgnProjectionService,
            EmployeeEventPublisher employeeEventPublisher
    ) {
        this.employees = employees;
        this.salaryNgnProjectionService = salaryNgnProjectionService;
        this.employeeEventPublisher = employeeEventPublisher;
    }

    @Transactional
    public EmployeeResponse create(CreateEmployeeRequest request) {
        if (employees.existsByEmailIgnoreCase(request.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Employee email already exists");
        }
        Employee e = new Employee();
        e.setEmail(request.email().trim().toLowerCase());
        e.setFullName(request.fullName().trim());
        e.setDepartment(trimToNull(request.department()));
        e.setSalaryAmount(request.salaryAmount());
        e.setSalaryCurrency(request.salaryCurrency().trim().toUpperCase());
        employees.save(e);
        employeeEventPublisher.publish(EmployeeEventType.CREATED, e.getId(), e.getEmail(), e.getFullName());
        return toResponse(e);
    }

    @Transactional(readOnly = true)
    public EmployeeResponse get(UUID id) {
        Employee e = employees.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
        return toResponse(e);
    }

    @Transactional
    public EmployeeResponse update(UUID id, UpdateEmployeeRequest request) {
        Employee e = employees.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
        if (!e.getEmail().equalsIgnoreCase(request.email())
                && employees.existsByEmailIgnoreCase(request.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already in use");
        }
        e.setEmail(request.email().trim().toLowerCase());
        e.setFullName(request.fullName().trim());
        e.setDepartment(trimToNull(request.department()));
        e.setSalaryAmount(request.salaryAmount());
        e.setSalaryCurrency(request.salaryCurrency().trim().toUpperCase());
        employees.save(e);
        employeeEventPublisher.publish(EmployeeEventType.UPDATED, e.getId(), e.getEmail(), e.getFullName());
        return toResponse(e);
    }

    @Transactional
    public void delete(UUID id) {
        employees.findById(id).ifPresent(e -> {
            employees.delete(e);
            employeeEventPublisher.publish(EmployeeEventType.DELETED, e.getId(), e.getEmail(), e.getFullName());
        });
    }

    private EmployeeResponse toResponse(Employee e) {
        return new EmployeeResponse(
                e.getId(),
                e.getEmail(),
                e.getFullName(),
                e.getDepartment(),
                e.getSalaryAmount(),
                e.getSalaryCurrency(),
                salaryNgnProjectionService.salaryInNgn(e.getSalaryAmount(), e.getSalaryCurrency()),
                e.getCreatedAt(),
                e.getUpdatedAt()
        );
    }

    private static String trimToNull(String s) {
        if (s == null) {
            return null;
        }
        String t = s.trim();
        return t.isEmpty() ? null : t;
    }
}
