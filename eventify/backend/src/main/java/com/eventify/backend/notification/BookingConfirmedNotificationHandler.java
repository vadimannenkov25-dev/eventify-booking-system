package com.eventify.backend.notification;

import com.eventify.backend.bot.TelegramNotificationService;
import com.eventify.backend.dto.notification.BookingConfirmedNotificationDto;
import com.eventify.backend.dto.notification.NotificationEvent;
import com.eventify.backend.dto.other.NotificationType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookingConfirmedNotificationHandler implements NotificationHandler {

    private final TelegramNotificationService telegramService;

    @Override
    public boolean canHandle(NotificationEvent event) {
        return event.type() == NotificationType.BOOKING_CONFIRMED;
    }

    @Override
    public void handle(NotificationEvent event) {
        BookingConfirmedNotificationDto dto = (BookingConfirmedNotificationDto) event.payload();

        if (dto.telegramChatId() != null) {
            String text = "Ваше бронирование подтверждено на мероприятие: " + dto.eventTitle();

            telegramService.notify(dto.telegramChatId(), text);
        }

    }
}
