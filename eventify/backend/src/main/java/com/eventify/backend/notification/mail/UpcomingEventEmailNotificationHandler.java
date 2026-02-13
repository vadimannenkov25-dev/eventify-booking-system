package com.eventify.backend.notification.mail;

import com.eventify.backend.dto.notification.NotificationEvent;
import com.eventify.backend.dto.notification.UpcomingEventReminderDto;
import com.eventify.backend.dto.other.NotificationType;
import com.eventify.backend.notification.NotificationHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UpcomingEventEmailNotificationHandler implements NotificationHandler {

    private final EmailNotificationService emailService;

    @Override
    public boolean canHandle(NotificationEvent event) {
        return event.type() == NotificationType.UPCOMING_EVENT_REMINDER;
    }

    @Override
    public void handle(NotificationEvent event) {

        UpcomingEventReminderDto dto =
                (UpcomingEventReminderDto) event.payload();

        String subject = "Напоминание о мероприятии";
        String text = """
                Здравствуйте!
                
                Напоминаем, что вы забронировали участие в мероприятии:
                
                "%s"
                
                Дата и время: %s
                
                С уважением,
                Eventify
                """.formatted(
                dto.eventTitle(),
                dto.eventDateTime()
        );

        emailService.notify(dto.userEmail(), subject, text);
    }
}
