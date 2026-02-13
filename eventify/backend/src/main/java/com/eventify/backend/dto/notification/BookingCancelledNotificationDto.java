package com.eventify.backend.dto.notification;

public record BookingCancelledNotificationDto(
        Long userId,
        String eventTitle,
        int ticketCount,
        Long telegramChatId
        ) {
}
