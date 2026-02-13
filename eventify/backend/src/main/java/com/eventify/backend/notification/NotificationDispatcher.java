package com.eventify.backend.notification;

import com.eventify.backend.dto.notification.NotificationEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationDispatcher {

    private final List<NotificationHandler> handlers;

    public void dispatch(NotificationEvent event) {
        handlers.stream()
                .filter(h -> h.canHandle(event))
                .forEach(h -> h.handle(event));
    }
}
