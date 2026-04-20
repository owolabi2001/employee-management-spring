# 06 — Service-to-service HTTP with OpenFeign + LoadBalancer

## Why Feign here?

**OpenFeign** gives a small Java interface that mirrors the remote HTTP API. Together with **Spring Cloud LoadBalancer**, calls like `lb://currency-service` resolve through **Eureka** to a concrete instance.

## Client interface

[CurrencyRateFeignClient.java](../services/employee-service/src/main/java/com/example/employee/employee/integration/CurrencyRateFeignClient.java):

- `name = "currency-service"` matches `spring.application.name` in currency-service.
- `path = "/api/v1/rates"` prefixes all methods.

## Internal API key interceptor

`currency-service` protects its REST API with header `X-Internal-Api-Key` (see [InternalApiKeyFilter.java](../services/currency-service/src/main/java/com/example/employee/currency/security/InternalApiKeyFilter.java)). The Feign configuration adds that header in [CurrencyFeignConfiguration.java](../services/employee-service/src/main/java/com/example/employee/employee/integration/CurrencyFeignConfiguration.java).

**Shared header name (DRY):** [InternalApiHeaders.java](../services/employee-service/src/main/java/com/example/employee/employee/integration/InternalApiHeaders.java) duplicates only the string constant (not a hard dependency on the currency module).

## Timeouts

See `feign.client.config` in [application.yml](../services/employee-service/src/main/resources/application.yml).

## Gateway vs Feign

- **Browser/Postman → Gateway → currency:** the gateway adds the internal header via `AddRequestHeader` in [application.yml](../services/api-gateway/src/main/resources/application.yml).
- **employee-service → currency:** Feign interceptor adds the same header server-side.

## Compared to `RestClient`

Spring 6’s `RestClient` is excellent for imperative calls. Feign adds **declarative** APIs and integrates cleanly with **service discovery** — the tradeoff is an extra Spring Cloud dependency.

---

**Next:** [07-email-spring-mail.md](07-email-spring-mail.md).
