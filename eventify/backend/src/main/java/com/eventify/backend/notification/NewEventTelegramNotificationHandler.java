package com.eventify.backend.notification;

import com.eventify.backend.bot.TelegramNotificationService;
import com.eventify.backend.dto.notification.NotificationEvent;
import com.eventify.backend.dto.other.NotificationType;
import com.eventify.backend.repository.NotificationPreferencesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NewEventTelegramNotificationHandler implements NotificationHandler {

    private final NotificationPreferencesRepository preferencesRepository;
    private final TelegramNotificationService telegramService;

    @Override
    public boolean canHandle(NotificationEvent event) {
        return event.type() == NotificationType.NEW_EVENT;
    }

    @Override
    public void handle(NotificationEvent event) {
        Long eventId = (Long) event.payload();

        preferencesRepository.findUsersForNewEventNotification(eventId)
                .forEach(dto -> {
                    String text = "Новое мероприятие: " + dto.eventTitle();
                    telegramService.notify(dto.telegramChatId(), text);
                });
    }
}
