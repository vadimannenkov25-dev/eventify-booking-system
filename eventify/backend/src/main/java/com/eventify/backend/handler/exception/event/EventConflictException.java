package com.eventify.backend.handler.exception.event;

import com.eventify.backend.handler.exception.ConflictException;

public class EventConflictException extends ConflictException {
    public EventConflictException(String message) {
        super("EVENT_CONFLICT", message);
    }

    public static EventConflictException alreadyStarted() {
        return new EventConflictException("Нельзя изменить уже начавшееся мероприятие");
    }

    public static EventConflictException hasBookings() {
        return new EventConflictException("Нельзя удалить мероприятие с бронированиями");
    }
}
