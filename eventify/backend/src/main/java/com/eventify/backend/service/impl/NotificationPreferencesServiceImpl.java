package com.eventify.backend.service.impl;

import com.eventify.backend.dto.notification.NotificationPreferencesDto;
import com.eventify.backend.entity.NotificationPreferencesEntity;
import com.eventify.backend.entity.UserEntity;
import com.eventify.backend.handler.exception.notification.NotificationNotFoundException;
import com.eventify.backend.mapper.NotificationPreferencesMapper;
import com.eventify.backend.repository.NotificationPreferencesRepository;
import com.eventify.backend.repository.UserRepository;
import com.eventify.backend.security.currentuser.CurrentUser;
import com.eventify.backend.service.NotificationPreferencesService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class NotificationPreferencesServiceImpl implements NotificationPreferencesService {

    private final NotificationPreferencesRepository repository;
    private final UserRepository userRepository;
    private final CurrentUser currentUser;
    private final NotificationPreferencesMapper mapper;

    @Override
    @Transactional(readOnly = true)
    public NotificationPreferencesDto getMyPreferences() {
        return repository.findByUserId(currentUser.getId())
                .map(mapper::toDto)
                .orElseGet(() -> new NotificationPreferencesDto(
                        false,
                        false,
                        null
                ));
    }

    @Override
    public NotificationPreferencesDto updateMyPreferences(NotificationPreferencesDto dto) {
        NotificationPreferencesEntity entity =
                repository.findByUserId(currentUser.getId())
                        .orElseGet(this::createDefault);

        mapper.update(entity, dto);

        return mapper.toDto(repository.save(entity));
    }

    @Override
    public void deleteMyPreferences() {
        repository.findByUserId(currentUser.getId())
                .ifPresent(repository::delete);
    }

    private NotificationPreferencesEntity createDefault() {
        UserEntity user = userRepository.findById(currentUser.getId())
                .orElseThrow(NotificationNotFoundException::new);

        NotificationPreferencesEntity entity =
                new NotificationPreferencesEntity();
        entity.setUser(user);
        entity.setNotifyNewEvents(false);
        entity.setNotifyUpcoming(false);
        entity.setNotifyBeforeHours(null);

        return entity;
    }
}
