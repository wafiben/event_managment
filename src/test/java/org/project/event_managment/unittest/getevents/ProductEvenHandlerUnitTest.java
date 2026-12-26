package org.project.event_managment.unittest.getevents;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.project.event_managment.domain.EventEntity;
import org.project.event_managment.domain.EventType;
import org.project.event_managment.domain.Status;
import org.project.event_managment.domain.errors.ProductEventNotDefined;
import org.project.event_managment.infrastructure.EventStoreRepoInMemory;
import org.project.event_managment.port.in.ProductCreatedHandler;
import org.project.event_managment.port.out.EventStoreRepo;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProductEvenHandlerUnitTest {
    private EventStoreRepo eventStoreRepo;

    private ProductCreatedHandler eventHandler;

    @BeforeEach
    void setUp() {
        this.eventStoreRepo = new EventStoreRepoInMemory();
        eventHandler = new ProductCreatedHandler(eventStoreRepo);
    }


    @Test
    void shouldHandleThrowAnErrorWhenEventIsNotProductCreated() {
        EventEntity event = new EventEntity(
                "evt-product-001",
                Status.PENDING,
                "2026-12-26T15:30:00Z",
                EventType.USER_REGISTERED
        );

        assertThrows(ProductEventNotDefined.class,
                () -> eventHandler.handle(event));
    }


    @Test
    void shouldHandleProductCreatedEventSuccessfully() {
        EventEntity event = new EventEntity(
                "evt-product-001",
                Status.PENDING,
                "2026-12-26T15:30:00Z",
                EventType.PRODUCT_CREATED
        );

        eventHandler.handle(event);

        var events = eventStoreRepo.listEvents(null);

        assertEquals(1, events.size());
    }

}
