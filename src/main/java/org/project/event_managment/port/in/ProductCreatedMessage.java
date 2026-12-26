package org.project.event_managment.port.in;

public record ProductCreatedMessage(
        String eventId,
        String eventType,
        String createdAt,
        String productName,
        String categoryName) {
}