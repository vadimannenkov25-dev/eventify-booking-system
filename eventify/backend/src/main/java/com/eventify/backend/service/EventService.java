package com.eventify.backend.service;

import com.eventify.backend.dto.event.EventCreateRequestDto;
import com.eventify.backend.dto.event.EventResponseDto;
import com.eventify.backend.dto.event.EventUpdateRequestDto;
import com.eventify.backend.dto.event.PageableEventResponseDto;
import com.eventify.backend.dto.pageable.PageableDto;

import java.time.OffsetDateTime;

public interface EventService {

    PageableEventResponseDto getEvents(
            OffsetDateTime from,
            OffsetDateTime to,
            PageableDto pageable
    );

    EventResponseDto getEventById(Long id);

    EventResponseDto createEvent(EventCreateRequestDto request);

    EventResponseDto updateEvent(Long id, EventUpdateRequestDto request);

    void deleteEvent(Long id);
}
