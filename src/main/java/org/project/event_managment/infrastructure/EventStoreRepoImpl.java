package org.project.event_managment.infrastructure;

import org.project.event_managment.domain.EventEntity;
import org.project.event_managment.domain.mapper.EventMapper;
import org.project.event_managment.handlers.getevents.GetEventsQuery;
import org.project.event_managment.port.out.EventStoreRepo;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class EventStoreRepoImpl implements EventStoreRepo {

    private final EventJpaRepository eventJpaRepository;
    private final EventMapper eventJpaMapper;

    public EventStoreRepoImpl(EventJpaRepository eventJpaRepository, EventMapper eventJpaMapper) {
        this.eventJpaRepository = eventJpaRepository;
        this.eventJpaMapper = eventJpaMapper;
    }

    @Override
    public List<EventEntity> listEvents(GetEventsQuery query) {
        return eventJpaRepository.findByFilters(
                        query.type(),
                        query.status(),
                        query.from(),
                        query.to()
                ).stream()
                .map(eventJpaMapper::toDomain)
                .toList();
    }


    public void saveEvent(EventEntity event) {
        EventJpaEntity entity = eventJpaMapper.toJpa(event);
        entity.setId(UUID.fromString(event.getId()));
        eventJpaRepository.save(entity);
    }

    @Override
    public Optional<EventEntity> findById(String id) {
        return eventJpaRepository.findById(UUID.fromString(id))
                .map(eventJpaMapper::toDomain);
    }
}