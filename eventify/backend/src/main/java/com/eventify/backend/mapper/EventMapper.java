package com.eventify.backend.mapper;

import com.eventify.backend.dto.event.EventCreateRequestDto;
import com.eventify.backend.dto.event.EventResponseDto;
import com.eventify.backend.dto.event.EventUpdateRequestDto;
import com.eventify.backend.entity.EventEntity;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface EventMapper {

    EventResponseDto toDto(EventEntity entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "availableTickets", source = "totalTickets")
    @Mapping(target = "bookings", ignore = true)
    EventEntity fromCreate(EventCreateRequestDto dto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void update(
            @MappingTarget EventEntity entity,
            EventUpdateRequestDto dto
    );
}
