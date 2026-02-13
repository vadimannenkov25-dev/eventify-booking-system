package com.eventify.backend.repository;

import com.eventify.backend.dto.notification.UpcomingEventReminderDto;
import com.eventify.backend.entity.BookingEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.OffsetDateTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<BookingEntity, Long>,
        JpaSpecificationExecutor<BookingEntity> {

    List<BookingEntity> findAllByUserId(Long userId);

    @Query("""
            select new com.eventify.backend.dto.notification.UpcomingEventReminderDto(
            b.id,
            u.id,
            u.email,
            e.title,
            e.dateTime
            )
            from BookingEntity b
            join b.user u
            join b.event e
            join u.notificationPreferences p
            where b.confirmed = true
            and p.notifyUpcoming = true
            and p.notifyBeforeHours is not null
            and e.dateTime > :now
            and e.dateTime <= :until
            """)
    List<UpcomingEventReminderDto> findUpcomingEventReminders(
            @Param("now") OffsetDateTime now,
            @Param("until") OffsetDateTime until
    );
}
