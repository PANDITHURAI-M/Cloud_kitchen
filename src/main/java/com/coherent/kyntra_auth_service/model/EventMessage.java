package com.coherent.kyntra_auth_service.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
public class EventMessage {

    private String eventId;        // UUID
    private String eventType;      // CUSTOMER_SIGNED_UP
    private String aggregateId;    // customerId
    private String source;         // CUSTOMER_SERVICE
    private Map<String, Object> payload;
    private LocalDateTime createdAt;
}
