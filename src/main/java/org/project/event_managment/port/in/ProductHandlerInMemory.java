package org.project.event_managment.port.in;

import org.project.event_managment.domain.EventEntity;
import org.project.event_managment.port.out.EventStoreRepo;

import java.util.ArrayList;
import java.util.List;

public class ProductHandlerInMemory implements EventHandler {

    private List<EventEntity> evenets = new ArrayList<>();

    private EventStoreRepo eventStoreRepo;

    @Override
    public void handle(EventEntity event) {
        eventStoreRepo.saveEvent(event);
    }
}
