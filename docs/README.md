# Spring Boot employee platform — documentation index

## Reading order (recommended)

Read in this order for the smoothest learning curve. Filenames use numbers **00–10**, but **that numeric order is not the best pedagogy** (chapter **09** fits after security; chapter **06** fits after **09**; chapter **10** belongs right after data modeling).

1. [00-java-generics-and-syntax.md](00-java-generics-and-syntax.md) — skim first if Java feels rusty.
2. [01-spring-boot-core.md](01-spring-boot-core.md)
3. [08-local-dev-docker-compose.md](08-local-dev-docker-compose.md) — get Postgres, RabbitMQ, and Eureka running so you can experiment while reading.
4. [02-web-rest-validation.md](02-web-rest-validation.md)
5. [03-data-jpa-postgres-schemas.md](03-data-jpa-postgres-schemas.md)
6. [10-database-transactions-and-performance.md](10-database-transactions-and-performance.md) — transactions, indexes, and `EXPLAIN` while JPA is fresh.
7. [04-security-jwt-roles.md](04-security-jwt-roles.md)
8. [09-gateway-and-discovery.md](09-gateway-and-discovery.md)
9. [05-messaging-rabbitmq.md](05-messaging-rabbitmq.md)
10. [06-service-to-service-http.md](06-service-to-service-http.md)
11. [07-email-spring-mail.md](07-email-spring-mail.md)

**Optional:** reading strictly **00 → 01 → … → 10** matches filenames only; it is weaker because **gateway (09)** is easier after **JWT (04)**, and **Feign (06)** is easier after **Eureka (09)**.

---

## Chapter index (files 0–10)

| Ch | Topic |
|----|--------|
| [00](00-java-generics-and-syntax.md) | Generics, `Optional`, records, lambdas, streams — mapped to this repo |
| [01](01-spring-boot-core.md) | Boot fundamentals, configuration, pragmatic layering (SRP/DRY) |
| [02](02-web-rest-validation.md) | REST controllers, validation, HTTP semantics including DELETE |
| [03](03-data-jpa-postgres-schemas.md) | JPA entities, Flyway, Postgres schemas, soft delete vs hard delete |
| [04](04-security-jwt-roles.md) | JWT, `Argon2PasswordEncoder`, roles, method security |
| [05](05-messaging-rabbitmq.md) | RabbitMQ exchanges, routing keys, listeners |
| [06](06-service-to-service-http.md) | OpenFeign, LoadBalancer, Eureka service IDs |
| [07](07-email-spring-mail.md) | Spring Mail, SMTP env vars, async from listeners |
| [08](08-local-dev-docker-compose.md) | Docker Compose, startup order, ports |
| [09](09-gateway-and-discovery.md) | Spring Cloud Gateway, Eureka, `lb://` routes |
| [10](10-database-transactions-and-performance.md) | `@Transactional`, indexing, N+1, `EXPLAIN`, HikariCP |

---

## Code map (high level)

| Area | Module / path |
|------|------------------|
| Registry | [services/eureka-server](../services/eureka-server/) |
| Edge | [services/api-gateway](../services/api-gateway/) |
| Auth + JWT issuance | [services/auth-service](../services/auth-service/) |
| Employee CRUD + events + Feign | [services/employee-service](../services/employee-service/) |
| FX provider seam (`CurrencyRateProvider`, default **open-er**) | [services/currency-service](../services/currency-service/) |
| Email consumer | [services/notification-service](../services/notification-service/) |
| Shared queue contracts | [shared/shared-events](../shared/shared-events/) |
