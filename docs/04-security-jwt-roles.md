# 04 — Security: JWT, roles, and Argon2id passwords

## Password storage (Argon2id)

**Never store plaintext passwords.** This project uses Spring Security’s **`Argon2PasswordEncoder`** (Argon2id) in [PasswordConfig.java](../services/auth-service/src/main/java/com/example/employee/auth/config/PasswordConfig.java).

- **Encoding:** `passwordEncoder.encode(plain)` before save.
- **Verification:** `passwordEncoder.matches(plain, hash)` on login — see [AuthApplicationService.java](../services/auth-service/src/main/java/com/example/employee/auth/service/AuthApplicationService.java).

**Why Argon2?** It is memory-hard and recommended by OWASP for new systems compared to older schemes (for example plain SHA-1).

**Tuning:** `Argon2PasswordEncoder.defaultsForSpringSecurity_v5_8()` picks sensible defaults; for production you may externalize memory/iterations/parallelism via configuration.

## JWT issuance (auth-service)

RSA keys live under `classpath:keys/` (see [JwtConfig.java](../services/auth-service/src/main/java/com/example/employee/auth/config/JwtConfig.java)). Tokens are built in [TokenService.java](../services/auth-service/src/main/java/com/example/employee/auth/token/TokenService.java) with:

- `iss` (issuer): `auth-service` — must match resource servers ([JwtIssuerConstants.java](../services/employee-service/src/main/java/com/example/employee/employee/security/JwtIssuerConstants.java)).
- `roles` claim: strings like `ROLE_HR` for Spring Security.

## Resource servers (employee-service)

[SecurityConfig.java](../services/employee-service/src/main/java/com/example/employee/employee/security/SecurityConfig.java) configures:

- `oauth2ResourceServer().jwt(...)` with a **public key** decoder.
- `JwtAuthenticationConverter` mapping the `roles` claim to granted authorities.

## Method security

[EmployeeController.java](../services/employee-service/src/main/java/com/example/employee/employee/web/EmployeeController.java) uses `@PreAuthorize`:

- Writes: `hasAnyRole('ADMIN','HR')`
- Reads: `hasAnyRole('ADMIN','HR')` **or** `@employeeSecurity.canReadEmployee(#id, authentication)` for self-read — see [EmployeePermissionEvaluator.java](../services/employee-service/src/main/java/com/example/employee/employee/security/EmployeePermissionEvaluator.java).

---

**Next (recommended):** [09-gateway-and-discovery.md](09-gateway-and-discovery.md).
