package com.example.employee.employee.web;

import com.example.employee.employee.service.EmployeeApplicationService;
import com.example.employee.employee.web.dto.CreateEmployeeRequest;
import com.example.employee.employee.web.dto.EmployeeCursorPageResponse;
import com.example.employee.employee.web.dto.EmployeeOffsetPageResponse;
import com.example.employee.employee.web.dto.EmployeeResponse;
import com.example.employee.employee.web.dto.UpdateEmployeeRequest;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/employees")
@Validated
public class EmployeeController {

    private final EmployeeApplicationService employeeApplicationService;

    public EmployeeController(EmployeeApplicationService employeeApplicationService) {
        this.employeeApplicationService = employeeApplicationService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public EmployeeResponse create(@Valid @RequestBody CreateEmployeeRequest request) {
        return employeeApplicationService.create(request);
    }

    /**
     * Offset / page-based pagination (Spring Data {@code Pageable}: {@code page}, {@code size}).
     * Sort is fixed to {@code createdAt DESC, id DESC}.
     */
    @GetMapping("/offset")
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public EmployeeOffsetPageResponse listOffset(
            @PageableDefault(size = 20) Pageable pageable
    ) {
        return employeeApplicationService.listOffset(pageable);
    }

    /**
     * Keyset (cursor) pagination. Optional {@code cursor} from the previous response; {@code limit} defaults to 20 (max 100).
     */
    @GetMapping("/cursor")
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public EmployeeCursorPageResponse listCursor(
            @RequestParam(defaultValue = "20") @Min(1) @Max(100) int limit,
            @RequestParam(required = false) String cursor
    ) {
        return employeeApplicationService.listCursor(limit, cursor);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','HR') or @employeeSecurity.canReadEmployee(#id, authentication)")
    public EmployeeResponse get(@PathVariable UUID id) {
        return employeeApplicationService.get(id);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public EmployeeResponse update(@PathVariable UUID id, @Valid @RequestBody UpdateEmployeeRequest request) {
        return employeeApplicationService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public void delete(@PathVariable UUID id) {
        employeeApplicationService.delete(id);
    }
}
