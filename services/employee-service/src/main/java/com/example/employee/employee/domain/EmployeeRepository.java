package com.example.employee.employee.domain;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EmployeeRepository extends JpaRepository<Employee, UUID> {

    Optional<Employee> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);

    Page<Employee> findAllByOrderByCreatedAtDescIdDesc(Pageable pageable);

    /**
     * Keyset page after {@code (anchorCreatedAt, anchorId)} in {@code createdAt DESC, id DESC} order.
     * When both anchors are {@code null}, returns the first page (no lower bound).
     */
    @Query("""
            SELECT e FROM Employee e
            WHERE (:anchorCreatedAt IS NULL AND :anchorId IS NULL)
               OR (e.createdAt < :anchorCreatedAt
                   OR (e.createdAt = :anchorCreatedAt AND e.id < :anchorId))
            ORDER BY e.createdAt DESC, e.id DESC
            """)
    List<Employee> findKeysetPage(
            @Param("anchorCreatedAt") Instant anchorCreatedAt,
            @Param("anchorId") UUID anchorId,
            Pageable pageable
    );
}
