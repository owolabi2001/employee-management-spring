package com.example.employee.employee.messaging;

import com.example.employee.events.EmployeeEventType;
import com.example.employee.events.EmployeeLifecycleEvent;
import com.example.employee.events.RabbitRouting;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class EmployeeEventPublisher {

    private final RabbitTemplate rabbitTemplate;

    public EmployeeEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publish(EmployeeEventType type, UUID employeeId, String email, String fullName) {
        EmployeeLifecycleEvent payload = EmployeeLifecycleEvent.of(type, employeeId, email, fullName);
        String routingKey = switch (type) {
            case CREATED -> RabbitRouting.ROUTING_CREATED;
            case UPDATED -> RabbitRouting.ROUTING_UPDATED;
            case DELETED -> RabbitRouting.ROUTING_DELETED;
        };
        rabbitTemplate.convertAndSend(RabbitRouting.EMPLOYEE_EVENTS_EXCHANGE, routingKey, payload);
    }
}
