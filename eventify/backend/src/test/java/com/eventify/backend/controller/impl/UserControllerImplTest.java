package com.eventify.backend.controller.impl;

import com.eventify.backend.dto.notification.NotificationPreferencesDto;
import com.eventify.backend.service.NotificationPreferencesService;
import com.eventify.backend.service.TelegramLinkService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("UserControllerImpl Unit Tests")
class UserControllerImplTest {

    @Mock
    private NotificationPreferencesService notificationPreferencesService;

    @Mock
    private TelegramLinkService telegramLinkService;

    @InjectMocks
    private UserControllerImpl userController;

    private NotificationPreferencesDto preferencesDto;

    @BeforeEach
    void setUp() {
        preferencesDto = NotificationPreferencesDto.builder()
                .notifyNewEvents(true)
                .notifyUpcoming(true)
                .notifyBeforeHours(3)
                .build();
    }

    @Test
    void getNotificationPreferences_ShouldReturnPreferences() {
        when(notificationPreferencesService.getMyPreferences())
                .thenReturn(preferencesDto);

        ResponseEntity<NotificationPreferencesDto> response =
                userController.getNotificationPreferences();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(preferencesDto, response.getBody());

        verify(notificationPreferencesService).getMyPreferences();
    }

    @Test
    void updateNotificationPreferences_ShouldReturnUpdatedPreferences() {
        when(notificationPreferencesService.updateMyPreferences(preferencesDto))
                .thenReturn(preferencesDto);

        ResponseEntity<NotificationPreferencesDto> response =
                userController.updateNotificationPreferences(preferencesDto);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(preferencesDto, response.getBody());

        verify(notificationPreferencesService)
                .updateMyPreferences(preferencesDto);
    }

    @Test
    void deleteNotificationPreferences_ShouldReturnNoContent() {
        doNothing().when(notificationPreferencesService).deleteMyPreferences();

        ResponseEntity<Void> response =
                userController.deleteNotificationPreferences();

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());

        verify(notificationPreferencesService).deleteMyPreferences();
    }

    @Test
    void linkTelegram_ShouldReturnLink() {
        String link = "https://t.me/my_bot?start=abc123";

        when(telegramLinkService.generateLink())
                .thenReturn(link);

        ResponseEntity<String> response =
                userController.linkTelegram();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(link, response.getBody());

        verify(telegramLinkService).generateLink();
    }
}