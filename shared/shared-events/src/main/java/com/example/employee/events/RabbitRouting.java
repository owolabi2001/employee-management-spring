package com.example.employee.events;

/**
 * DRY: single place for exchange / routing keys used by producer and consumer.
 */
public final class RabbitRouting {

    public static final String EMPLOYEE_EVENTS_EXCHANGE = "employee.events";
    public static final String ROUTING_CREATED = "employee.created";
    public static final String ROUTING_UPDATED = "employee.updated";
    public static final String ROUTING_DELETED = "employee.deleted";

    private RabbitRouting() {
    }
}
