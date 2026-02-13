package com.eventify.backend.handler.exception.notification;

import com.eventify.backend.handler.exception.NotFoundException;

public class NotificationNotFoundException extends NotFoundException {
    public NotificationNotFoundException() {
        super("NOTIFICATION_NOT_FOUND", "Настройки уведомлений не найдены");
    }
}
