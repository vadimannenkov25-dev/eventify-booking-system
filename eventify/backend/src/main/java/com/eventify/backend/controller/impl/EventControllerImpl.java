package com.eventify.backend.controller.impl;

import com.eventify.backend.controller.api.EventController;
import com.eventify.backend.dto.event.EventResponseDto;
import com.eventify.backend.dto.event.PageableEventResponseDto;
import com.eventify.backend.dto.pageable.PageableDto;
import com.eventify.backend.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.time.OffsetDateTime;

@RestController
@RequiredArgsConstructor
public class EventControllerImpl implements EventController {

    private final EventService eventService;

    @Override
    public ResponseEntity<PageableEventResponseDto> getEvents(
            OffsetDateTime from,
            OffsetDateTime to,
            PageableDto pageable
    ) {
        return ResponseEntity.ok(
                eventService.getEvents(from, to, pageable)
        );
    }

    @Override
    public ResponseEntity<EventResponseDto> getEventById(Long id) {
        return ResponseEntity.ok(
                eventService.getEventById(id)
        );
    }
}
