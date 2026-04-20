# 08 — Local development: Docker Compose and startup order

## What Compose provides

[docker-compose.yml](../docker-compose.yml) starts:

- **PostgreSQL 16** on `localhost:5432` (database `employeedb`, user/password `employee`/`employee`).
- **RabbitMQ 3.13** with management UI on `http://localhost:15672` (guest/guest).

Eureka is **not** containerized here; run it from Maven/IDE.

## Recommended startup order

1. `docker compose up -d` (Postgres + RabbitMQ).
2. **eureka-server** (`./mvnw -pl services/eureka-server spring-boot:run`).
3. Domain services (**auth**, **currency**, **employee**, **notification**) — any order after Eureka is up, but **auth** before you need tokens.
4. **api-gateway** last (or anytime after Eureka); it needs the registry to resolve `lb://...`.

## Ports (defaults)

| Component | Port |
|-----------|------|
| api-gateway | 8080 |
| auth-service | 8081 |
| employee-service | 8082 |
| currency-service | 8083 |
| notification-service | 8084 |
| eureka-server | 8761 |

Use **8080** for normal HTTP calls through the gateway.

## Common pitfalls

- **Flyway failures:** ensure Postgres is healthy before starting apps (`docker compose ps`).
- **Rabbit connection refused:** start RabbitMQ before **employee-service** and **notification-service**.
- **Eureka UNKNOWN / flapping:** wait until Eureka shows **UP** before hitting the gateway.

---

**Next (recommended):** [09-gateway-and-discovery.md](09-gateway-and-discovery.md).
