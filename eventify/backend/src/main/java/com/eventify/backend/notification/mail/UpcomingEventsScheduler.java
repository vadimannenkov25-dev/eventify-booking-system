package com.eventify.backend.notification.mail;

import com.eventify.backend.dto.notification.NotificationEvent;
import com.eventify.backend.dto.notification.UpcomingEventReminderDto;
import com.eventify.backend.dto.other.NotificationType;
import com.eventify.backend.notification.NotificationDispatcher;
import com.eventify.backend.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UpcomingEventsScheduler {

    private final BookingRepository bookingRepository;
    private final NotificationDispatcher dispatcher;

    @Scheduled(cron = "0 0 * * * *")
    public void notifyUpcomingEvents() {
        OffsetDateTime now = OffsetDateTime.now();
        OffsetDateTime max = now.plusHours(24);

        List<UpcomingEventReminderDto> reminders =
                bookingRepository.findUpcomingEventReminders(now, max);

        log.info("Found {} upcoming reminders", reminders.size());

        reminders.forEach(dto ->
                dispatcher.dispatch(
                        new NotificationEvent(
                                NotificationType.UPCOMING_EVENT_REMINDER,
                                dto
                        )
                ));

    }
}
