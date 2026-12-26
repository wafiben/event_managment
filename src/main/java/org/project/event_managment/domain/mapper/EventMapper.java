package org.project.event_managment.domain.mapper;

import org.project.event_managment.controller.EventResponseDTO;
import org.project.event_managment.domain.EventEntity;
import org.project.event_managment.domain.EventType;
import org.project.event_managment.domain.Status;
import org.project.event_managment.infrastructure.EventJpaEntity;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Component
public class EventMapper {
    public EventResponseDTO toDTO(EventEntity domain) {
        if (domain == null) return null;
        return new EventResponseDTO(
                domain.getId(),
                domain.getType().toString(),
                domain.getStatus() != null ? domain.getStatus().name() : null,
                domain.getCreatedAt()
        );
    }

    public EventEntity toDomain(EventJpaEntity jpa) {
        if (jpa == null) return null;
        return new EventEntity(
                jpa.getId().toString(),
                jpa.getStatus() != null ? Status.valueOf(jpa.getStatus()) : null,
                jpa.getCreatedAt() != null ? jpa.getCreatedAt().toString() : null,
                EventType.valueOf(jpa.getType())
        );
    }

    public EventJpaEntity toJpa(EventEntity domain) {
        if (domain == null) return null;
        return new EventJpaEntity(
                null,
                domain.getType().name(),
                domain.getStatus() != null ? domain.getStatus().name() : null,
                domain.getCreatedAt() != null
                        ? LocalDateTime.ofInstant(Instant.parse(domain.getCreatedAt()), ZoneOffset.UTC)
                        : null
        );
    }
}