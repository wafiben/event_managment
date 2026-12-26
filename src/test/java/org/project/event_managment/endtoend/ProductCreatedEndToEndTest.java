package org.project.event_managment.endtoend;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.project.event_managment.config.RabbitMQConfig;
import org.project.event_managment.domain.EventType;
import org.project.event_managment.domain.Status;
import org.project.event_managment.infrastructure.EventJpaRepository;
import org.project.event_managment.port.in.ProductCreatedMessage;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.Duration;
import java.time.Instant;
import java.util.UUID;

import static org.awaitility.Awaitility.await;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProductCreatedEndToEndTest extends AbstractIntegrationTest {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Autowired
    private EventJpaRepository eventJpaRepository;

    @BeforeEach
    void setUp() {
        eventJpaRepository.deleteAll();
    }

    @Test
    void shouldReceiveProductCreatedMessageAndPersistEvent() {

        // Given
        UUID eventId = UUID.randomUUID();

        ProductCreatedMessage message = new ProductCreatedMessage(
                eventId.toString(),
                "PRODUCT_CREATED",
                Instant.now().toString(),
                "Laptop",
                "Electronics"
        );

        // When
        rabbitTemplate.convertAndSend(
                "",
                RabbitMQConfig.PRODUCT_CREATED_QUEUE,
                message
        );

        // Then
        await()
                .atMost(Duration.ofSeconds(10))
                .untilAsserted(() -> {
                    var savedEvent = eventJpaRepository.findById(eventId);

                    assertTrue(savedEvent.isPresent());
                    assertEquals(EventType.PRODUCT_CREATED.name(), savedEvent.get().getType());
                    assertEquals(Status.PENDING.name(), savedEvent.get().getStatus());
                    assertEquals(eventId, savedEvent.get().getId());
                });
    }
}