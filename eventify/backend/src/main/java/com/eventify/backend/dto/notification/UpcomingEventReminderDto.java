package com.eventify.backend.dto.notification;

import java.time.OffsetDateTime;

public record UpcomingEventReminderDto(
        Long bookingId,
        Long userId,
        String userEmail,
        String eventTitle,
        OffsetDateTime eventDateTime
) {}
