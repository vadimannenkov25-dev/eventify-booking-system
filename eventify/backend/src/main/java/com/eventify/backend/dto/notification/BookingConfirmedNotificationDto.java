package com.eventify.backend.dto.notification;

public record BookingConfirmedNotificationDto(
        String eventTitle,
        Long telegramChatId
) {
}
