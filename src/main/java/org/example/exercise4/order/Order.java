package org.example.exercise4.order;

import java.util.List;
import java.util.UUID;

public  record Order(String userId, List<String> items) {
    public String generateOrderId() {
        return "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public String generateSessionId() {
        return "SESS-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public String generateCorrelationId() {
        return "CORR-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}