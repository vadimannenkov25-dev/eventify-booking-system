package com.eventify.backend.mapper;

import com.eventify.backend.dto.notification.NotificationPreferencesDto;
import com.eventify.backend.entity.NotificationPreferencesEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface NotificationPreferencesMapper {

    NotificationPreferencesDto toDto(NotificationPreferencesEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    NotificationPreferencesEntity fromDto(NotificationPreferencesDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    void update(
            @MappingTarget NotificationPreferencesEntity entity,
            NotificationPreferencesDto dto
    );
}
