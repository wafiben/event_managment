package org.project.event_managment.domain.mapper;

import org.project.event_managment.controller.EventResponseDTO;
import org.project.event_managment.domain.EventEntity;
import org.project.event_managment.domain.EventType;
import org.project.event_managment.domain.Status;
import org.project.event_managment.infrastructure.EventJpaEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.UUID;

@Component
public class EventMapper {

    public EventResponseDTO toDTO(EventEntity domain) {
        if (domain == null) return null;
        return new EventResponseDTO(
                domain.getId(),
                domain.getType().name(),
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
                UUID.fromString(domain.getId()),
                domain.getType().name(),
                domain.getStatus() != null ? domain.getStatus().name() : null,
                parseDate(domain.getCreatedAt())
        );
    }

    private LocalDateTime parseDate(String value) {
        if (value == null) return null;

        TemporalAccessor date = DateTimeFormatter.ISO_DATE_TIME
                .parseBest(value, OffsetDateTime::from, LocalDateTime::from);

        if (date instanceof OffsetDateTime withZone) {
            return withZone.withOffsetSameInstant(ZoneOffset.UTC).toLocalDateTime();
        }
        return (LocalDateTime) date;
    }
}