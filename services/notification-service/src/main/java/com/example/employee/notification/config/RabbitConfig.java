package com.example.employee.notification.config;

import com.example.employee.events.RabbitRouting;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String EMPLOYEE_QUEUE = "notification.employee.lifecycle";

    @Bean
    public TopicExchange employeeEventsExchange() {
        return new TopicExchange(RabbitRouting.EMPLOYEE_EVENTS_EXCHANGE, true, false);
    }

    @Bean
    public Queue employeeLifecycleQueue() {
        return new Queue(EMPLOYEE_QUEUE, true);
    }

    @Bean
    public Binding employeeCreatedBinding(Queue employeeLifecycleQueue, TopicExchange employeeEventsExchange) {
        return BindingBuilder.bind(employeeLifecycleQueue)
                .to(employeeEventsExchange)
                .with("employee.#");
    }
}
