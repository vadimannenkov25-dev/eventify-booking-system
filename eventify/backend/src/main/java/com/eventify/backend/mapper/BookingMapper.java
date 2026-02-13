package com.eventify.backend.mapper;

import com.eventify.backend.dto.booking.BookingResponseDto;
import com.eventify.backend.entity.BookingEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BookingMapper {

    @Mapping(source = "event", target = "event")
    @Mapping(source = "user.email", target = "customerEmail")
    BookingResponseDto toDto(BookingEntity entity);
}
