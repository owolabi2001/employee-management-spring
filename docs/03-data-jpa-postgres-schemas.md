# 03 — JPA, Flyway, and Postgres schemas

## One database, multiple schemas

All services share the `employeedb` database (see [docker-compose.yml](../docker-compose.yml)) but use **different Postgres schemas**:

| Service | Schema | Flyway location |
|---------|--------|-----------------|
| auth | `auth` | [V1__auth_schema.sql](../services/auth-service/src/main/resources/db/migration/V1__auth_schema.sql) |
| employee | `employee` | [V1__employee_schema.sql](../services/employee-service/src/main/resources/db/migration/V1__employee_schema.sql) |
| currency | `currency` | [V1__currency_schema.sql](../services/currency-service/src/main/resources/db/migration/V1__currency_schema.sql) |
| notification | `notification` | [V1__notification_schema.sql](../services/notification-service/src/main/resources/db/migration/V1__notification_schema.sql) |

**Hibernate:** `spring.jpa.properties.hibernate.default_schema` pins JPA to the correct schema.

**Flyway:** `spring.flyway.schemas` + `default-schema` apply migrations in the right namespace.

## Entities

Example: [Employee.java](../services/employee-service/src/main/java/com/example/employee/employee/domain/Employee.java) maps to `employee.employees` via `@Table(schema = "employee", name = "employees")`.

## Hard delete vs soft delete

This learning build uses **hard delete** for employees (row removed). A common production alternative is **soft delete**: add `deleted_at TIMESTAMPTZ`, filter it in queries, and keep history. Chapter [10](10-database-transactions-and-performance.md) touches indexing implications.

---

**Next (recommended):** [10-database-transactions-and-performance.md](10-database-transactions-and-performance.md).
