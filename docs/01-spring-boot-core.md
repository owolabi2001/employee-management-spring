# 01 — Spring Boot core (and pragmatic layering)

## Auto-configuration

Spring Boot **auto-configuration** wires defaults when jars are on the classpath (for example: Jackson + Tomcat when `spring-boot-starter-web` is present). You override behavior with **properties** and **beans**.

## Configuration properties

Each service exposes `src/main/resources/application.yml`. Cross-cutting keys include:

- `spring.application.name` — used as the **Eureka service id** (for example `employee-service`).
- `server.port` — direct port when not using the gateway.

## Profiles

You can add `application-local.yml` (not committed) for machine-specific overrides. The `auth-service` uses `@Profile("!test")` on [AuthDataSeed.java](../services/auth-service/src/main/java/com/example/employee/auth/bootstrap/AuthDataSeed.java) to skip seeding in tests.

## Pragmatic layering (SRP / DRY)

This repo follows **thin controllers, fat application services**:

| Layer | Responsibility | Example |
|--------|----------------|---------|
| Web | HTTP mapping, status codes, validation entry | [EmployeeController.java](../services/employee-service/src/main/java/com/example/employee/employee/web/EmployeeController.java) |
| Application | Use-case orchestration, transactions | [EmployeeApplicationService.java](../services/employee-service/src/main/java/com/example/employee/employee/service/EmployeeApplicationService.java) |
| Domain / persistence | Entities + Spring Data JPA | [Employee.java](../services/employee-service/src/main/java/com/example/employee/employee/domain/Employee.java) |
| Integration | Feign, Rabbit publishing | [CurrencyRateFeignClient.java](../services/employee-service/src/main/java/com/example/employee/employee/integration/CurrencyRateFeignClient.java), [EmployeeEventPublisher.java](../services/employee-service/src/main/java/com/example/employee/employee/messaging/EmployeeEventPublisher.java) |

**DRY example:** routing keys and exchange name live once in [RabbitRouting.java](../shared/shared-events/src/main/java/com/example/employee/events/RabbitRouting.java).

**YAGNI:** we did not add extra abstraction layers around Feign beyond a small configuration class.

---

**Next (recommended order):** [08-local-dev-docker-compose.md](08-local-dev-docker-compose.md), then [02-web-rest-validation.md](02-web-rest-validation.md).
