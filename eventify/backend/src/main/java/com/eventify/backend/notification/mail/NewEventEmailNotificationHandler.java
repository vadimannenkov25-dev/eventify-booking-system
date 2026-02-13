package com.eventify.backend.notification.mail;

import com.eventify.backend.dto.notification.NotificationEvent;
import com.eventify.backend.dto.other.NotificationType;
import com.eventify.backend.notification.NotificationHandler;
import com.eventify.backend.repository.NotificationPreferencesRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NewEventEmailNotificationHandler implements NotificationHandler {

    private final NotificationPreferencesRepository preferencesRepository;
    private final EmailNotificationService emailService;

    @Override
    public boolean canHandle(NotificationEvent event) {
        return event.type() == NotificationType.NEW_EVENT;
    }

    @Override
    public void handle(NotificationEvent event) {
        Long eventId = (Long) event.payload();

        preferencesRepository.findUsersForNewEventNotification(eventId)
                .forEach(dto -> {
                    String subject = "Новое мероприятие на Eventify: " + dto.eventTitle();
                    String text = """
                            Здравствуйте!
                            
                            Появилось новое мероприятие:
                            
                            "%s"
                            
                            Дата и время: %s
                            
                            С уважением,
                            Eventify
                            """.formatted(
                            dto.eventTitle(),
                            dto.eventDateTime()
                    );

                    emailService.notify(
                            dto.userEmail(),
                            subject,
                            text
                    );
                });
    }
}
