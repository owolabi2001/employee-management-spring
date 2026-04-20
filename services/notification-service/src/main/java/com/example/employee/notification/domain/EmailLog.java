package com.example.employee.notification.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;

@Entity
@Table(name = "email_log", schema = "notification")
public class EmailLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "event_id", nullable = false, unique = true, length = 64)
    private String eventId;

    @Column(name = "recipient_email", nullable = false)
    private String recipientEmail;

    @Column(nullable = false, length = 500)
    private String subject;

    @Column(name = "sent_at", nullable = false)
    private Instant sentAt = Instant.now();

    protected EmailLog() {
    }

    public EmailLog(String eventId, String recipientEmail, String subject) {
        this.eventId = eventId;
        this.recipientEmail = recipientEmail;
        this.subject = subject;
    }
}
