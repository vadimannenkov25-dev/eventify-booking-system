package com.eventify.backend.service;

import com.eventify.backend.dto.booking.BookingResponseDto;
import com.eventify.backend.dto.booking.CreateBookingRequestDto;
import com.eventify.backend.dto.booking.PageableBookingResponseDto;
import com.eventify.backend.dto.booking.UpdateBookingRequestDto;
import com.eventify.backend.dto.pageable.PageableDto;

import java.util.List;

public interface BookingService {

    List<BookingResponseDto> getMyBookings();

    BookingResponseDto createBooking(CreateBookingRequestDto request);

    BookingResponseDto updateBooking(Long id, UpdateBookingRequestDto request);

    BookingResponseDto getBookingById(Long id);

    void cancelBooking(Long id);

    PageableBookingResponseDto getAllBookings(
            Long eventId,
            Boolean unconfirmedOnly,
            PageableDto pageable
    );

    void confirmBooking(Long id);

    void deleteBooking(Long id);
}
