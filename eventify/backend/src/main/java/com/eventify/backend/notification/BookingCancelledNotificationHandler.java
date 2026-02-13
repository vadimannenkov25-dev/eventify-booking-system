package com.eventify.backend.notification;

import com.eventify.backend.bot.TelegramNotificationService;
import com.eventify.backend.dto.notification.BookingCancelledNotificationDto;
import com.eventify.backend.dto.notification.NotificationEvent;
import com.eventify.backend.dto.other.NotificationType;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BookingCancelledNotificationHandler implements NotificationHandler {

    private final TelegramNotificationService telegramService;

    @Override
    public boolean canHandle(NotificationEvent event) {
        return event.type() == NotificationType.BOOKING_CANCELLED;
    }

    @Override
    public void handle(NotificationEvent event) {
        BookingCancelledNotificationDto data = (BookingCancelledNotificationDto) event.payload();

        if (data.telegramChatId() != null) {
            String text = "Бронирование отменено\n" +
                    "Мероприятие: " + data.eventTitle();
            telegramService.notify(data.telegramChatId(), text);
        }
    }
}
