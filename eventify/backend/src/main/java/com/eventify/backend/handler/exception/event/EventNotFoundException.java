package com.eventify.backend.handler.exception.event;

import com.eventify.backend.handler.exception.NotFoundException;

public class EventNotFoundException extends NotFoundException {
    public EventNotFoundException(Long id) {
        super("EVENT_NOT_FOUND", "Мероприятие с id=" + id + " не найдено");
    }
}
