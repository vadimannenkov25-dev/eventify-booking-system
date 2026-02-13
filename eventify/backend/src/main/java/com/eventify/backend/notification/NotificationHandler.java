package com.eventify.backend.notification;

import com.eventify.backend.dto.notification.NotificationEvent;

public interface NotificationHandler {

    boolean canHandle(NotificationEvent event);

    void handle(NotificationEvent event);
}
