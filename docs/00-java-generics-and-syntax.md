# 00 — Java syntax you will see in this repo

This chapter is a **reading map**, not a full Java course. Open the linked types in your IDE as you read.

## Generics

- **Repositories:** `JpaRepository<Employee, UUID>` in [EmployeeRepository.java](../services/employee-service/src/main/java/com/example/employee/employee/domain/EmployeeRepository.java) — the first type parameter is the entity, the second is the id type.
- **Spring APIs:** `Optional<Employee>`, `List<String>`, Feign interfaces — type parameters tell the compiler what is inside the container.

**Wildcard rule of thumb:** prefer **specific generics** in application code; wildcards (`? extends Foo`) appear more in library APIs.

## `java.util.Optional`

- **Repository returns:** `Optional<UserAccount> findByEmailIgnoreCase(...)` in [UserAccountRepository.java](../services/auth-service/src/main/java/com/example/employee/auth/domain/UserAccountRepository.java).
- **Service usage:** call sites use `.orElseThrow(...)` or `.ifPresent(...)` — see [EmployeeApplicationService.java](../services/employee-service/src/main/java/com/example/employee/employee/service/EmployeeApplicationService.java) for `findById` + `orElseThrow` with HTTP exceptions.

**Practice:** avoid returning `Optional` from **public fields**; use it as a return type from lookups.

## Records

- **DTOs and events:** `EmployeeLifecycleEvent` in [EmployeeLifecycleEvent.java](../shared/shared-events/src/main/java/com/example/employee/events/EmployeeLifecycleEvent.java) and request DTOs such as `RegisterRequest` in auth-service are **immutable data carriers** with generated `equals`/`hashCode`.

## Lambdas and method references

- **Feign:** `RequestInterceptor` uses a lambda in [CurrencyFeignConfiguration.java](../services/employee-service/src/main/java/com/example/employee/employee/integration/CurrencyFeignConfiguration.java).

## Annotations

- **Spring:** `@Configuration`, `@Bean`, `@Service`, `@Transactional`, `@PreAuthorize` — metadata consumed by Spring to build the runtime model.
- **JPA:** `@Entity`, `@Table(schema = "...")` — map classes to SQL tables.

## `var`

Used sparingly where the right-hand side makes the type obvious (local variables only).

## Streams

`user.getRoles().stream().map(...).collect(...)` pattern appears when building JWT role strings in [TokenService.java](../services/auth-service/src/main/java/com/example/employee/auth/token/TokenService.java).

---

**Next:** [01-spring-boot-core.md](01-spring-boot-core.md).
