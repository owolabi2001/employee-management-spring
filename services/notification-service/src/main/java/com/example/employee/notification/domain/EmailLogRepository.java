package com.example.employee.notification.domain;

import org.springframework.data.jpa.repository.JpaRepository;

public interface EmailLogRepository extends JpaRepository<EmailLog, Long> {

    boolean existsByEventId(String eventId);
}
