# Employee platform (Spring Boot learning build)

Multi-module microservices sample: **Eureka**, **Spring Cloud Gateway**, **JWT** (RS256), **Postgres** (per-service schema), **RabbitMQ**, **OpenFeign + LoadBalancer**, **Argon2id** passwords, and **SMTP** notifications.

## Prerequisites

- JDK **17**
- Docker (for Postgres + RabbitMQ)
- Optional: local SMTP (see [docs/07-email-spring-mail.md](docs/07-email-spring-mail.md))

## Quick start

1. Start infrastructure:

   ```bash
   docker compose up -d
   ```

2. Start **Eureka** first, then other services (each in its own terminal or your IDE):

   ```bash
   ./mvnw -pl services/eureka-server spring-boot:run
   ./mvnw -pl services/api-gateway spring-boot:run
   ./mvnw -pl services/auth-service spring-boot:run
   ./mvnw -pl services/currency-service spring-boot:run
   ./mvnw -pl services/employee-service spring-boot:run
   ./mvnw -pl services/notification-service spring-boot:run
   ```

3. Use the **API Gateway** at `http://localhost:8080` (single entry). Eureka dashboard: `http://localhost:8761`.

## Demo users (seeded by `auth-service`)

| Email           | Password      | Roles        |
|-----------------|---------------|--------------|
| `hr@local.dev`  | `ChangeMe!123`| HR, EMPLOYEE |
| `admin@local.dev` | `ChangeMe!123` | ADMIN    |

Register new users via `POST /api/v1/auth/register` (default role: **EMPLOYEE**). Passwords must be **8–128 characters** and include **at least one letter and one digit** (see `RegisterRequest` validation).

## Internal API key

`currency-service` expects header `X-Internal-Api-Key`. Default value: `changeme-internal` (override with `INTERNAL_API_KEY`). The gateway adds this header on `/api/v1/rates/**`; **employee-service** sends the same header via Feign.

## Swagger UI (springdoc-openapi)

Each REST service exposes **Swagger UI** when running on its direct port (not through the gateway in this setup):

| Service | Swagger UI |
|---------|------------|
| auth-service (`8081`) | [http://localhost:8081/swagger-ui.html](http://localhost:8081/swagger-ui.html) |
| employee-service (`8082`) | [http://localhost:8082/swagger-ui.html](http://localhost:8082/swagger-ui.html) — click **Authorize** and paste `Bearer <jwt>` from login |
| currency-service (`8083`) | [http://localhost:8083/swagger-ui.html](http://localhost:8083/swagger-ui.html) — **Authorize** with header `X-Internal-Api-Key` (`changeme-internal` by default) |

OpenAPI JSON: `/v3/api-docs` on each service.

## Employee listing (pagination)

Requires **HR** or **ADMIN** JWT.

| Style | HTTP | Notes |
|--------|------|--------|
| **Offset / page** | `GET /api/v1/employees/offset?page=0&size=20` | Spring `Pageable`; sort fixed to `createdAt` desc, `id` desc. |
| **Cursor / keyset** | `GET /api/v1/employees/cursor?limit=20` then `?limit=20&cursor=<nextCursor>` | Stable when rows are inserted; `nextCursor` from previous JSON. |

Through the gateway: prefix with `http://localhost:8080` and the same paths.

## Exchange rates

`currency-service` uses **`CurrencyRateProvider`** with default implementation **`OpenErCurrencyRateProvider`** (free [open.er-api.com](https://open.er-api.com) JSON). Set `app.currency.provider=stub` for offline demos.

## Learning path

See **[docs/README.md](docs/README.md)** for the recommended documentation reading order and chapter index (00–10).
