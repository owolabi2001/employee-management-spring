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

## Swagger / OpenAPI (springdoc)

This project uses **springdoc-openapi** (`springdoc-openapi-starter-webmvc-ui`) on **auth-service**, **employee-service**, and **currency-service**. The UI is at **`/swagger-ui.html`** and the machine-readable spec at **`/v3/api-docs`**.

- **Auth:** only public auth endpoints appear; Swagger paths are permitted without login in [SecurityConfig.java](../services/auth-service/src/main/java/com/example/employee/auth/config/SecurityConfig.java).
- **Employee:** Swagger UI is **permitAll**; **Try it out** on `/api/v1/employees/**` still needs a **JWT** — use **Authorize → bearer-jwt** (see [OpenApiConfig.java](../services/employee-service/src/main/java/com/example/employee/employee/config/OpenApiConfig.java)) with a token from `POST /api/v1/auth/login`.
- **Currency:** use **Authorize → internal-api-key** with the same value as `X-Internal-Api-Key` (see [OpenApiConfig.java](../services/currency-service/src/main/java/com/example/employee/currency/config/OpenApiConfig.java)).

See the root [README.md](../README.md) for direct URLs and ports.

---

**Next:** [03-data-jpa-postgres-schemas.md](03-data-jpa-postgres-schemas.md).
