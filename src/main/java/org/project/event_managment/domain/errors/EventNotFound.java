package org.project.event_managment.domain.errors;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class EventNotFound extends BaseError {
    public EventNotFound() {
        super("EVENT_NOT_FOUND",
                HttpStatus.NOT_FOUND);
    }
}