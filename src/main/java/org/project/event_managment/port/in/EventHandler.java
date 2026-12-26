package org.project.event_managment.port.in;

import org.project.event_managment.domain.EventEntity;

public interface EventHandler {
    void handle(EventEntity event);
}