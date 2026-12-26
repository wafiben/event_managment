package org.project.event_managment.port.in;

import org.project.event_managment.domain.EventEntity;
import org.project.event_managment.domain.EventType;
import org.project.event_managment.domain.errors.ProductEventNotDefined;
import org.project.event_managment.port.out.EventStoreRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class ProductCreatedHandler implements EventHandler {

    private EventStoreRepo eventRepo;

    private static final Logger log = LoggerFactory.getLogger(ProductCreatedHandler.class);

    public ProductCreatedHandler(EventStoreRepo eventRepo) {
        this.eventRepo = eventRepo;
    }

    public void handle(EventEntity event) {
        if (event == null || event.getType() != EventType.PRODUCT_CREATED) {
            throw new ProductEventNotDefined();
        }

        if (eventRepo.findById(event.getId()).isPresent()) {
            log.info("Event {} already exists. Skipping.", event.getId());
            return;
        }

        eventRepo.saveEvent(event);

        log.info("Handling event {} created at {}", event.getId(), event.getCreatedAt());
    }
}