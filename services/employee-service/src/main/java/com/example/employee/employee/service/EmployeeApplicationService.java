package com.example.employee.employee.service;

import com.example.employee.employee.domain.Employee;
import com.example.employee.employee.domain.EmployeeRepository;
import com.example.employee.employee.messaging.EmployeeEventPublisher;
import com.example.employee.employee.pagination.EmployeeCursorAnchor;
import com.example.employee.employee.pagination.EmployeeCursorCodec;
import com.example.employee.employee.salary.SalaryNgnProjectionService;
import com.example.employee.employee.web.dto.CreateEmployeeRequest;
import com.example.employee.employee.web.dto.EmployeeCursorPageResponse;
import com.example.employee.employee.web.dto.EmployeeOffsetPageResponse;
import com.example.employee.employee.web.dto.EmployeeResponse;
import com.example.employee.employee.web.dto.UpdateEmployeeRequest;
import com.example.employee.events.EmployeeEventType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;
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

    /**
     * Offset / page-based listing. Sort is fixed to {@code createdAt DESC, id DESC} for stable paging.
     */
    @Transactional(readOnly = true)
    public EmployeeOffsetPageResponse listOffset(Pageable pageable) {
        Pageable fixed = PageRequest.of(
                pageable.getPageNumber(),
                Math.min(Math.max(pageable.getPageSize(), 1), 100),
                Sort.by(Sort.Order.desc("createdAt"), Sort.Order.desc("id"))
        );
        Page<Employee> page = employees.findAllByOrderByCreatedAtDescIdDesc(fixed);
        return new EmployeeOffsetPageResponse(
                page.getContent().stream().map(this::toResponse).toList(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.getNumber(),
                page.getSize(),
                page.isFirst(),
                page.isLast()
        );
    }

    /**
     * Keyset (cursor) listing using the same sort order as {@link #listOffset(Pageable)}.
     */
    @Transactional(readOnly = true)
    public EmployeeCursorPageResponse listCursor(int limit, String cursorToken) {
        int capped = Math.min(Math.max(limit, 1), 100);
        EmployeeCursorAnchor anchor;
        try {
            anchor = (cursorToken == null || cursorToken.isBlank())
                    ? null
                    : EmployeeCursorCodec.decode(cursorToken);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid cursor: " + ex.getMessage());
        }

        Instant anchorCreatedAt = anchor != null ? anchor.createdAt() : null;
        UUID anchorId = anchor != null ? anchor.id() : null;

        Pageable pageable = PageRequest.of(
                0,
                capped + 1,
                Sort.by(Sort.Order.desc("createdAt"), Sort.Order.desc("id"))
        );
        List<Employee> slice = employees.findKeysetPage(anchorCreatedAt, anchorId, pageable);
        boolean hasNext = slice.size() > capped;
        List<Employee> window = hasNext ? slice.subList(0, capped) : slice;
        List<EmployeeResponse> content = window.stream().map(this::toResponse).toList();

        String nextCursor = null;
        if (hasNext && !window.isEmpty()) {
            Employee last = window.get(window.size() - 1);
            nextCursor = EmployeeCursorCodec.encode(new EmployeeCursorAnchor(last.getCreatedAt(), last.getId()));
        }
        return new EmployeeCursorPageResponse(content, nextCursor, hasNext, capped);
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
