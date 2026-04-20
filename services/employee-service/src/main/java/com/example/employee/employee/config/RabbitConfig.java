package com.example.employee.employee.config;

import com.example.employee.events.RabbitRouting;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    @Bean
    public TopicExchange employeeEventsExchange() {
        return new TopicExchange(RabbitRouting.EMPLOYEE_EVENTS_EXCHANGE, true, false);
    }
}
