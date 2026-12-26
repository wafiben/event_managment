package org.project.event_managment.port.in;

import org.project.event_managment.config.RabbitMQConfig;
import org.project.event_managment.domain.EventEntity;
import org.project.event_managment.domain.EventType;
import org.project.event_managment.domain.Status;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class ProductCreatedListener {

    private final ProductCreatedHandler handler;

    public ProductCreatedListener(ProductCreatedHandler handler) {
        this.handler = handler;
    }

    @RabbitListener(queues = RabbitMQConfig.PRODUCT_CREATED_QUEUE)
    public void onMessage(ProductCreatedMessage message) {
        EventEntity event = new EventEntity();
        event.setId(message.eventId());
        event.setType(EventType.PRODUCT_CREATED);
        event.setCreatedAt(message.createdAt());
        event.setStatus(Status.PENDING);
        handler.handle(event);
    }
}