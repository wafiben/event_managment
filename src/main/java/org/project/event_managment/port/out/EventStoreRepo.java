package org.project.event_managment.port.out;

import org.project.event_managment.domain.EventEntity;
import org.project.event_managment.handlers.getevents.GetEventsQuery;

import java.util.List;
import java.util.Optional;

public interface EventStoreRepo {
    List<EventEntity> listEvents(GetEventsQuery query);

    void saveEvent(EventEntity event);

    Optional<EventEntity> findById(String id);
}
