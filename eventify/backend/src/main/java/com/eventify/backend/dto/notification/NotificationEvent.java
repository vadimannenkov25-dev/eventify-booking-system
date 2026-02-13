package com.eventify.backend.dto.notification;

import com.eventify.backend.dto.other.NotificationType;

public record NotificationEvent(NotificationType type, Object payload) {
}
