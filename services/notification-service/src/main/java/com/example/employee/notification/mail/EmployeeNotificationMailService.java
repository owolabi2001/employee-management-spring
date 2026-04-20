package com.example.employee.notification.mail;

import com.example.employee.events.EmployeeEventType;
import com.example.employee.events.EmployeeLifecycleEvent;
import com.example.employee.notification.domain.EmailLog;
import com.example.employee.notification.domain.EmailLogRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmployeeNotificationMailService {

    private static final Logger log = LoggerFactory.getLogger(EmployeeNotificationMailService.class);

    private final JavaMailSender mailSender;
    private final EmailLogRepository emailLogRepository;

    public EmployeeNotificationMailService(JavaMailSender mailSender, EmailLogRepository emailLogRepository) {
        this.mailSender = mailSender;
        this.emailLogRepository = emailLogRepository;
    }

    @Transactional
    public void sendForEvent(EmployeeLifecycleEvent event) {
        if (emailLogRepository.existsByEventId(event.eventId())) {
            log.debug("Skipping duplicate event {}", event.eventId());
            return;
        }
        String subject = switch (event.type()) {
            case CREATED -> "Welcome to Employee Platform";
            case UPDATED -> "Your employee profile was updated";
            case DELETED -> "Your employee profile was removed";
        };
        String body = """
                Hello %s,

                Event: %s
                Employee id: %s

                — Employee Platform (notification-service)
                """.formatted(event.fullName(), event.type(), event.employeeId());

        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(event.email());
        msg.setSubject(subject);
        msg.setText(body);
        mailSender.send(msg);

        emailLogRepository.save(new EmailLog(event.eventId(), event.email(), subject));
        log.info("Sent {} email to {}", event.type(), event.email());
    }
}
