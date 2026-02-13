package com.eventify.backend.repository;

import com.eventify.backend.dto.notification.NewEventNotificationDto;
import com.eventify.backend.entity.NotificationPreferencesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface NotificationPreferencesRepository extends JpaRepository<NotificationPreferencesEntity, Long> {

    Optional<NotificationPreferencesEntity> findByUserId(Long userId);

    @Query("""
            select new com.eventify.backend.dto.notification.NewEventNotificationDto(
            u.email,
            u.telegramChatId,
            e.title,
            e.dateTime
            )
            from UserEntity u
            join u.notificationPreferences p
            cross join EventEntity e
            where p.notifyNewEvents = true
            and u.email is not null
            and e.id = :eventId
            """)
    List<NewEventNotificationDto> findUsersForNewEventNotification(
            @Param("eventId") Long eventId
    );
}
