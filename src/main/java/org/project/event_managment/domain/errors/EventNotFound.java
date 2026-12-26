package org.project.event_managment.domain.errors;

import org.springframework.http.HttpStatus;

public class EventNotFound extends BaseError {
    public EventNotFound() {
        super("EVENT_NOT_FOUND",
                HttpStatus.NOT_FOUND);
    }
}