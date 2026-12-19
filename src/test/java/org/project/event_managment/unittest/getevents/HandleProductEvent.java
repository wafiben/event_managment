package org.project.event_managment.unittest.getevents;

import org.junit.jupiter.api.BeforeEach;
import org.project.event_managment.port.in.EventHandler;
import org.project.event_managment.port.in.ProductHandlerInMemory;

public class HandleProductEvent {

    private EventHandler eventHandler;

    @BeforeEach
    void setUp() {
        eventHandler = new ProductHandlerInMemory();
    }
}
