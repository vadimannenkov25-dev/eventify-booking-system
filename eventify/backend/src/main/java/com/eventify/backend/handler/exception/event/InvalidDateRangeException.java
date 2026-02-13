package com.eventify.backend.handler.exception.event;

import com.eventify.backend.handler.exception.BadRequestException;

public class InvalidDateRangeException extends BadRequestException {

    public InvalidDateRangeException() {
        super(
                "INVALID_DATE_RANGE",
                "`from` must be before or equal to `to`"
        );
    }
}
