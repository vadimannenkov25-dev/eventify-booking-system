package com.eventify.backend.dto.notification;

import java.time.OffsetDateTime;

public record NewEventNotificationDto(
        String userEmail,
        Long telegramChatId,
        String eventTitle,
        OffsetDateTime eventDateTime
) {
}
