# 07 — Email with Spring Mail (`JavaMailSender`)

## What runs where?

**notification-service** is **queue-driven** (no public REST in this sample). It consumes `EmployeeLifecycleEvent` messages and sends mail in [EmployeeNotificationMailService.java](../services/notification-service/src/main/java/com/example/employee/notification/mail/EmployeeNotificationMailService.java) using `JavaMailSender` + `SimpleMailMessage`.

## Configuration (real SMTP)

Set standard Spring Boot mail properties via **environment variables** (never commit secrets):

| Property | Example env |
|----------|-------------|
| `spring.mail.host` | `SPRING_MAIL_HOST` |
| `spring.mail.port` | `SPRING_MAIL_PORT` |
| `spring.mail.username` | `SPRING_MAIL_USERNAME` |
| `spring.mail.password` | `SPRING_MAIL_PASSWORD` |
| `spring.mail.properties.mail.smtp.auth` | `SPRING_MAIL_SMTP_AUTH` |
| `spring.mail.properties.mail.smtp.starttls.enable` | `SPRING_MAIL_SMTP_STARTTLS` |

Defaults in [application.yml](../services/notification-service/src/main/resources/application.yml) point at `localhost:1025` so a local capture server (for example Mailpit) can be used without credentials.

## HTML mail (next step)

`SimpleMailMessage` is plain text. For HTML templates, move to `MimeMessageHelper` + Thymeleaf or a template engine.

---

**Next (recommended order):** if you skipped it earlier, read [08-local-dev-docker-compose.md](08-local-dev-docker-compose.md).
