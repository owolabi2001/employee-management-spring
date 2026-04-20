# 05 — Messaging with RabbitMQ

## Topology

- **Topic exchange:** `employee.events` — constant in [RabbitRouting.java](../shared/shared-events/src/main/java/com/example/employee/events/RabbitRouting.java).
- **Routing keys:** `employee.created`, `employee.updated`, `employee.deleted`.

## Producer (employee-service)

[EmployeeEventPublisher.java](../services/employee-service/src/main/java/com/example/employee/employee/messaging/EmployeeEventPublisher.java) publishes `EmployeeLifecycleEvent` JSON after successful CRUD operations.

The exchange bean is declared in [RabbitConfig.java](../services/employee-service/src/main/java/com/example/employee/employee/config/RabbitConfig.java).

## Consumer (notification-service)

[EmployeeLifecycleListener.java](../services/notification-service/src/main/java/com/example/employee/notification/messaging/EmployeeLifecycleListener.java) listens on queue `notification.employee.lifecycle`, bound with `employee.#` in [RabbitConfig.java](../services/notification-service/src/main/java/com/example/employee/notification/config/RabbitConfig.java).

## Idempotency

Duplicate deliveries happen in real brokers. [EmailLogRepository.java](../services/notification-service/src/main/java/com/example/employee/notification/domain/EmailLogRepository.java) + unique `event_id` prevent sending the same email twice for the same logical event — see [EmployeeNotificationMailService.java](../services/notification-service/src/main/java/com/example/employee/notification/mail/EmployeeNotificationMailService.java).

---

**Next (recommended):** [06-service-to-service-http.md](06-service-to-service-http.md).
