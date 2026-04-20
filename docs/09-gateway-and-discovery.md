# 09 — Eureka service discovery + Spring Cloud Gateway

## Eureka

**eureka-server** ([services/eureka-server](../services/eureka-server/)) is a single-node registry for local learning. Each client sets:

```yaml
eureka.client.service-url.defaultZone: http://localhost:8761/eureka/
```

Clients register with `spring.application.name` (for example `employee-service`).

## Spring Cloud Gateway

**api-gateway** ([services/api-gateway](../services/api-gateway/)) exposes `server.port: 8080` and routes:

| Predicate | Downstream |
|-----------|------------|
| `/api/v1/auth/**` | `lb://auth-service` |
| `/api/v1/employees/**` | `lb://employee-service` |
| `/api/v1/rates/**` | `lb://currency-service` |

Configuration: [application.yml](../services/api-gateway/src/main/resources/application.yml).

**LoadBalancer:** `spring-cloud-starter-loadbalancer` is required for `lb://` URIs with Eureka.

## JWT at the edge

The gateway **forwards** the `Authorization` header by default. Resource servers (**employee-service**) still validate the JWT signature and issuer — **defense in depth**.

## Internal API key on `/rates`

`currency-service` requires `X-Internal-Api-Key`. The gateway adds it with `AddRequestHeader` so you can test rates through **8080** without manually setting the header in Postman.

## Why not Kubernetes DNS?

In Kubernetes, **Service** names often replace Eureka for stable DNS. The idea — **logical name → instances** — is the same; only the mechanism changes.

---

**Next:** [05-messaging-rabbitmq.md](05-messaging-rabbitmq.md) (if following the recommended syllabus order), then [06-service-to-service-http.md](06-service-to-service-http.md).
