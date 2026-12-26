package org.project.event_managment.handlers.getevents;

import org.project.event_managment.domain.EventEntity;
import org.project.event_managment.domain.errors.EventNotFound;
import org.project.event_managment.port.out.EventStoreRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GetEventsHandler {
    private final EventStoreRepo eventStoreRepo;

    public GetEventsHandler(EventStoreRepo eventStoreRepo) {
        this.eventStoreRepo = eventStoreRepo;
    }

    public List<EventEntity> getEvents(GetEventsQuery query) {
        return eventStoreRepo.listEvents(query);
    }

    public EventEntity getOneEvent(String id) {
        return eventStoreRepo.findById(id)
                .orElseThrow(EventNotFound::new);
    }
}