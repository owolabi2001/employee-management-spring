# 02 — Web layer: REST and validation

## Controllers

`@RestController` + `@RequestMapping` group endpoints. Example: [EmployeeController.java](../services/employee-service/src/main/java/com/example/employee/employee/web/EmployeeController.java).

## Request bodies and DTOs

Use **records** or POJOs for JSON mapping. Annotate with `jakarta.validation` constraints and enable validation with `@Valid` on the parameter:

- [RegisterRequest.java](../services/auth-service/src/main/java/com/example/employee/auth/web/dto/RegisterRequest.java)
- [CreateEmployeeRequest.java](../services/employee-service/src/main/java/com/example/employee/employee/web/dto/CreateEmployeeRequest.java)

## HTTP status codes

| Action | Typical status |
|--------|----------------|
| Create | `201 Created` (`@ResponseStatus(HttpStatus.CREATED)`) |
| Update | `200 OK` |
| Delete (idempotent) | `204 No Content` — see delete handler in [EmployeeController.java](../services/employee-service/src/main/java/com/example/employee/employee/web/EmployeeController.java) |

**Idempotent DELETE:** the service uses `findById(...).ifPresent(...)` in [EmployeeApplicationService.java](../services/employee-service/src/main/java/com/example/employee/employee/service/EmployeeApplicationService.java) so a second delete does not throw.

## Errors

`ResponseStatusException` is used for simple 404/409 flows in application services (for example duplicate email on register).

---

**Next:** [03-data-jpa-postgres-schemas.md](03-data-jpa-postgres-schemas.md).
