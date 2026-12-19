package org.project.event_managment.port.in;

import org.project.event_managment.domain.EventEntity;
import org.project.event_managment.port.out.EventStoreRepo;

public class ProductHandlerInMemory implements EventHandler {


    private EventStoreRepo eventStoreRepo;


    @Override
    public void handle(EventEntity event) {
        eventStoreRepo.saveEvent(event);
    }
}
