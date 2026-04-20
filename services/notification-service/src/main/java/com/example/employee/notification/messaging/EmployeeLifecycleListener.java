package com.example.employee.notification.messaging;

import com.example.employee.events.EmployeeLifecycleEvent;
import com.example.employee.notification.config.RabbitConfig;
import com.example.employee.notification.mail.EmployeeNotificationMailService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class EmployeeLifecycleListener {

    private final EmployeeNotificationMailService mailService;

    public EmployeeLifecycleListener(EmployeeNotificationMailService mailService) {
        this.mailService = mailService;
    }

    @RabbitListener(queues = RabbitConfig.EMPLOYEE_QUEUE)
    public void onEmployeeEvent(EmployeeLifecycleEvent event) {
        mailService.sendForEvent(event);
    }
}
