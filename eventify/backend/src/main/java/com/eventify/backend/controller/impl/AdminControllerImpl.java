package com.eventify.backend.controller.impl;

import com.eventify.backend.controller.api.AdminController;
import com.eventify.backend.dto.booking.PageableBookingResponseDto;
import com.eventify.backend.dto.event.EventCreateRequestDto;
import com.eventify.backend.dto.event.EventResponseDto;
import com.eventify.backend.dto.event.EventUpdateRequestDto;
import com.eventify.backend.dto.pageable.PageableDto;
import com.eventify.backend.service.BookingService;
import com.eventify.backend.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
public class AdminControllerImpl implements AdminController {

    private final EventService eventService;
    private final BookingService bookingService;

    @Override
    public ResponseEntity<EventResponseDto> createEvent(EventCreateRequestDto request) {
        EventResponseDto response = eventService.createEvent(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Override
    public ResponseEntity<EventResponseDto> updateEvent(Long id, EventUpdateRequestDto request) {
        return ResponseEntity.ok(
                eventService.updateEvent(id, request)
        );
    }

    @Override
    public ResponseEntity<Void> deleteEvent(Long id) {
        eventService.deleteEvent(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<PageableBookingResponseDto> getAllBookings(
            Long eventId,
            Boolean unconfirmedOnly,
            String pageable) {

        PageableDto pageableDto = PageableDto.fromJson(pageable);

        return ResponseEntity.ok(
                bookingService.getAllBookings(eventId, unconfirmedOnly, pageableDto)
        );
    }

    @Override
    public ResponseEntity<Void> confirmBooking(Long id) {
        bookingService.confirmBooking(id);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<Void> deleteBooking(Long id) {
        bookingService.deleteBooking(id);
        return ResponseEntity.noContent().build();
    }
}
