package com.eventify.backend.service;

import com.eventify.backend.dto.notification.NotificationPreferencesDto;

public interface NotificationPreferencesService {

    NotificationPreferencesDto getMyPreferences();

    NotificationPreferencesDto updateMyPreferences(NotificationPreferencesDto dto);

    void deleteMyPreferences();

}
