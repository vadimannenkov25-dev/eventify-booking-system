package com.eventify.backend.controller.impl;


import com.eventify.backend.controller.api.UserController;
import com.eventify.backend.dto.notification.NotificationPreferencesDto;
import com.eventify.backend.service.NotificationPreferencesService;
import com.eventify.backend.service.TelegramLinkService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UserControllerImpl implements UserController {

    private final NotificationPreferencesService notificationPreferencesService;
    private final TelegramLinkService telegramLinkService;

    @Override
    public ResponseEntity<NotificationPreferencesDto> getNotificationPreferences() {
        return ResponseEntity.ok(
                notificationPreferencesService.getMyPreferences()
        );
    }

    @Override
    public ResponseEntity<NotificationPreferencesDto> updateNotificationPreferences(NotificationPreferencesDto request) {
        return ResponseEntity.ok(
                notificationPreferencesService.updateMyPreferences(request)
        );
    }

    @Override
    public ResponseEntity<Void> deleteNotificationPreferences() {
        notificationPreferencesService.deleteMyPreferences();
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<String> linkTelegram() {
        return ResponseEntity.ok(
                telegramLinkService.generateLink()
        );
    }
}
