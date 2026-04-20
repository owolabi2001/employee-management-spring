# 10 — Transactions, indexing, and query performance

## Spring `@Transactional`

[EmployeeApplicationService.java](../services/employee-service/src/main/java/com/example/employee/employee/service/EmployeeApplicationService.java) uses:

- `@Transactional` on writes (create/update/delete) so publish + persist stay consistent for the database side (Rabbit is **not** enlisted in the DB transaction — see outbox note below).
- `@Transactional(readOnly = true)` on `get` to hint the connection / Hibernate.

**Propagation defaults:** `REQUIRED` — join the caller’s transaction if one exists.

**Rollback:** unchecked exceptions roll back; `ResponseStatusException` extends `RuntimeException` → rolls back.

## Indexing in this repo

Examples:

- `auth.users(email)` — unique lookup for login — [V1__auth_schema.sql](../services/auth-service/src/main/resources/db/migration/V1__auth_schema.sql).
- `employee.employees(email)` + `department` — [V1__employee_schema.sql](../services/employee-service/src/main/resources/db/migration/V1__employee_schema.sql).
- **Keyset pagination:** composite index on `(created_at DESC, id DESC)` — [V2__employee_keyset_index.sql](../services/employee-service/src/main/resources/db/migration/V2__employee_keyset_index.sql) — aligns with `ORDER BY created_at DESC, id DESC` used by [EmployeeRepository.findKeysetPage](../services/employee-service/src/main/java/com/example/employee/employee/domain/EmployeeRepository.java).

## N+1 selects

`UserAccount` uses `@ManyToMany(fetch = FetchType.EAGER)` for roles in [UserAccount.java](../services/auth-service/src/main/java/com/example/employee/auth/domain/UserAccount.java) — simple for learning, **not** ideal at scale (loads roles on every user read). Prefer `JOIN FETCH` queries or `@EntityGraph` for production paths.

## Pagination

The employee API supports **offset** pages (`/api/v1/employees/offset`) and **keyset** cursors (`/api/v1/employees/cursor`). Index the columns in the `ORDER BY` / keyset predicate — see the composite index above.

## `EXPLAIN (ANALYZE, BUFFERS)`

Run in `psql` against slow queries to see real timings and buffer hits. Example workflow:

1. `EXPLAIN ANALYZE SELECT ... FROM employee.employees WHERE email = '...';`
2. Verify it uses `idx_employee_email` (index scan) rather than a sequential scan on large tables.

## HikariCP

Pool settings live under `spring.datasource.hikari` (see auth-service `application.yml`). Exhausted pools manifest as **timeouts** under load — correlate with Feign/Rabbit timeouts.

## Transactional outbox (pattern name)

Publishing to Rabbit **after** a local DB commit without dual-write risk often uses an **outbox table** + relay process. This sample publishes directly for clarity; treat outbox as the production-grade next step.

---

**You finished the syllabus** — revisit [docs/README.md](README.md) anytime.
