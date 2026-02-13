package com.eventify.backend.handler.exception.booking;

import com.eventify.backend.handler.exception.BadRequestException;

public class NotEnoughTicketsException extends BadRequestException {

    public NotEnoughTicketsException() {
        super("NOT_ENOUGH_TICKETS", "Недостаточно свободных билетов");
    }
}
