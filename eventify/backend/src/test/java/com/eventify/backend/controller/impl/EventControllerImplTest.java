package com.eventify.backend.controller.impl;

import com.eventify.backend.dto.event.EventResponseDto;
import com.eventify.backend.dto.event.PageableEventResponseDto;
import com.eventify.backend.dto.pageable.PageableDto;
import com.eventify.backend.service.EventService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.OffsetDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
@DisplayName("EventControllerImpl Unit Tests")
class EventControllerImplTest {

    @Mock
    private EventService eventService;

    @InjectMocks
    private EventControllerImpl eventController;

    private PageableEventResponseDto pageableEventResponse;
    private EventResponseDto eventResponse;
    private PageableDto pageable;

    @BeforeEach
    void setUp() {
        pageableEventResponse = PageableEventResponseDto.builder()
                .totalElements(10L)
                .totalPages(2)
                .build();

        eventResponse = EventResponseDto.builder()
                .id(1L)
                .title("Test Event")
                .build();

        pageable = PageableDto.builder()
                .page(0)
                .size(10)
                .build();
    }

    @Test
    void getEvents_ShouldReturnPageableEvents() {
        OffsetDateTime from = OffsetDateTime.now().minusDays(1);
        OffsetDateTime to = OffsetDateTime.now().plusDays(1);

        when(eventService.getEvents(from, to, pageable))
                .thenReturn(pageableEventResponse);

        ResponseEntity<PageableEventResponseDto> response =
                eventController.getEvents(from, to, pageable);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(pageableEventResponse, response.getBody());

        verify(eventService).getEvents(from, to, pageable);
    }

    @Test
    void getEventById_ShouldReturnEvent() {
        Long eventId = 1L;
        when(eventService.getEventById(eventId))
                .thenReturn(eventResponse);

        ResponseEntity<EventResponseDto> response =
                eventController.getEventById(eventId);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(eventResponse, response.getBody());

        verify(eventService).getEventById(eventId);
    }
}