package org.project.event_managment.domain.errors;

import org.springframework.http.HttpStatus;


public class ProductEventNotDefined extends BaseError {
    public ProductEventNotDefined() {
        super("Not a PRODUCT_CREATED event",
                HttpStatus.BAD_REQUEST);
    }
}