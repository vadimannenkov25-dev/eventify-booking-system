package com.eventify.backend.controller.impl;

import com.eventify.backend.controller.api.BookingController;
import com.eventify.backend.dto.booking.BookingResponseDto;
import com.eventify.backend.dto.booking.CreateBookingRequestDto;
import com.eventify.backend.dto.booking.UpdateBookingRequestDto;
import com.eventify.backend.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class BookingControllerImpl implements BookingController {

    private final BookingService bookingService;

    @Override
    public ResponseEntity<List<BookingResponseDto>> getMyBookings() {
        return ResponseEntity.ok(bookingService.getMyBookings());
    }

    @Override
    public ResponseEntity<BookingResponseDto> getBookingById(Long id) {
        return ResponseEntity.ok(
                bookingService.getBookingById(id)
        );
    }


    @Override
    public ResponseEntity<BookingResponseDto> createBooking(CreateBookingRequestDto request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookingService.createBooking(request));
    }

    @Override
    public ResponseEntity<BookingResponseDto> updateBooking(Long id, UpdateBookingRequestDto request) {
        return ResponseEntity.ok(bookingService.updateBooking(id, request));
    }

    @Override
    public ResponseEntity<Void> cancelBooking(Long id) {
        bookingService.cancelBooking(id);
        return ResponseEntity.noContent().build();
    }
}
