package org.project.event_managment.endtoend;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.project.event_managment.controller.EventResponseDTO;
import org.project.event_managment.domain.EventEntity;
import org.project.event_managment.domain.EventType;
import org.project.event_managment.domain.Status;
import org.project.event_managment.infrastructure.EventJpaRepository;
import org.project.event_managment.infrastructure.EventStoreRepoImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.UUID;

import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class GetEventsEndToEndTest extends AbstractIntegrationTest {

    private String url;

    private RestTemplate restTemplate;

    @Autowired
    private EventStoreRepoImpl eventStoreRepoImpl;

    @Autowired
    private EventJpaRepository eventJpaRepository;


    @BeforeEach
    void setUp() {
        url = baseUrl() + "/events";
        restTemplate = new RestTemplate();
        eventJpaRepository.deleteAll();
    }

    @Test
    void shouldGetEvents() {
        // Given — save un événement en base
        EventEntity event = new EventEntity(
                UUID.randomUUID().toString(),
                Status.PUBLISHED,
                "2024-01-01T10:00:00",
                EventType.USER_REGISTERED
        );
        eventStoreRepoImpl.saveEvent(event);
        System.out.println("ss");

        // When — appel GET /events
        String url = "http://localhost:" + port + "/events";
        ResponseEntity<List> response = restTemplate.exchange(
                url,
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List>() {
                }
        );

        // Then
        assertEquals(200, response.getStatusCode().value());
    }

    @Test
    void shouldFilterByType() {
        // Given
        eventStoreRepoImpl.saveEvent(new EventEntity(UUID.randomUUID().toString(), Status.PUBLISHED, "2024-01-01T10:00:00", EventType.USER_REGISTERED));
        eventStoreRepoImpl.saveEvent(new EventEntity(UUID.randomUUID().toString(), Status.PUBLISHED, "2024-01-01T11:00:00", EventType.ORDER_CREATED));

        // When
        String endpoint = url + "?type=USER_REGISTERED";
        ResponseEntity<List> response = restTemplate.exchange(
                endpoint, HttpMethod.GET, null, new ParameterizedTypeReference<List>() {
                }
        );

        // Then
        assertEquals(200, response.getStatusCode().value());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void shouldFilterByStatus() {
        // Given
        eventStoreRepoImpl.saveEvent(new EventEntity(UUID.randomUUID().toString(), Status.PUBLISHED, "2024-01-01T10:00:00", EventType.USER_REGISTERED));
        eventStoreRepoImpl.saveEvent(new EventEntity(UUID.randomUUID().toString(), Status.FAILED, "2024-01-01T11:00:00", EventType.ORDER_CREATED));

        // When
        String url = "http://localhost:" + port + "/events?status=FAILED";
        ResponseEntity<List> response = restTemplate.exchange(
                url, HttpMethod.GET, null, new ParameterizedTypeReference<List>() {
                }
        );

        // Then
        assertEquals(200, response.getStatusCode().value());
        assertEquals(1, response.getBody().size());
    }

    @Test
    void shouldFilterByDateRange() {
        // Given
        eventStoreRepoImpl.saveEvent(new EventEntity(UUID.randomUUID().toString(), Status.PUBLISHED, "2024-01-01T08:00:00", EventType.USER_REGISTERED));
        eventStoreRepoImpl.saveEvent(new EventEntity(UUID.randomUUID().toString(), Status.PUBLISHED, "2024-01-01T12:00:00", EventType.ORDER_CREATED));
        eventStoreRepoImpl.saveEvent(new EventEntity(UUID.randomUUID().toString(), Status.PUBLISHED, "2024-01-01T18:00:00", EventType.ORDER_CREATED));

        // When
        String url = "http://localhost:" + port + "/events?from=2024-01-01T10:00:00&to=2024-01-01T15:00:00";
        ResponseEntity<List<EventResponseDTO>> response = restTemplate.exchange(
                url, HttpMethod.GET, null, new ParameterizedTypeReference<List<EventResponseDTO>>() {
                }
        );

        // Then
        assertEquals(200, response.getStatusCode().value());
        assertEquals(1, response.getBody().size());

        EventResponseDTO event = response.getBody().get(0);
        assertEquals(EventType.ORDER_CREATED.toString(), event.getType());
        assertEquals("PUBLISHED", event.getStatus());
    }

    @Test
    void shouldGetOneEvent() {
        // Given
        String id = UUID.randomUUID().toString();
        eventStoreRepoImpl.saveEvent(new EventEntity(id, Status.PUBLISHED, "2024-01-01T12:00:00Z", EventType.ORDER_CREATED));
        // When
        // When
        ResponseEntity<EventResponseDTO> response = restTemplate.getForEntity(
                baseUrl() + "/events/" + id, EventResponseDTO.class);

        // Then
        assertEquals(200, response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertEquals(id, response.getBody().getId());
        assertEquals(EventType.ORDER_CREATED.name(), response.getBody().getType());
        assertEquals(Status.PUBLISHED.name(), response.getBody().getStatus());

    }

    @Test
    void shouldReturn404WhenEventDoesNotExist() {
        String url = baseUrl() + "/events/" + UUID.randomUUID();

        assertThrows(HttpClientErrorException.NotFound.class,
                () -> restTemplate.getForEntity(url, String.class));
    }
}