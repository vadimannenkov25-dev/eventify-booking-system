package com.eventify.backend.controller.impl;

import com.eventify.backend.dto.booking.BookingResponseDto;
import com.eventify.backend.dto.booking.CreateBookingRequestDto;
import com.eventify.backend.dto.booking.UpdateBookingRequestDto;
import com.eventify.backend.service.BookingService;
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
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("BookingControllerImpl Unit Tests")
class BookingControllerImplTest {

    @Mock
    private BookingService bookingService;

    @InjectMocks
    private BookingControllerImpl bookingController;

    private BookingResponseDto bookingResponse;
    private CreateBookingRequestDto createBookingRequest;
    private UpdateBookingRequestDto updateBookingRequest;

    @BeforeEach
    void setUp() {
        bookingResponse = BookingResponseDto.builder()
                .id(1L)
                .customerEmail("user@test.com")
                .ticketCount(2)
                .confirmed(true)
                .timezone("UTC")
                .createdAt(OffsetDateTime.now())
                .expiryTime(OffsetDateTime.now().plusMinutes(15))
                .build();

        createBookingRequest = CreateBookingRequestDto.builder()
                .eventId(10L)
                .ticketCount(2)
                .build();

        updateBookingRequest = UpdateBookingRequestDto.builder()
                .ticketCount(3)
                .build();
    }

    @Test
    void getMyBookings_ShouldReturnListOfBookings() {
        List<BookingResponseDto> bookings = List.of(bookingResponse);
        when(bookingService.getMyBookings()).thenReturn(bookings);

        ResponseEntity<List<BookingResponseDto>> response =
                bookingController.getMyBookings();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(bookings, response.getBody());

        verify(bookingService).getMyBookings();
    }

    @Test
    void getBookingById_ShouldReturnBooking() {
        Long bookingId = 1L;
        when(bookingService.getBookingById(bookingId))
                .thenReturn(bookingResponse);

        ResponseEntity<BookingResponseDto> response =
                bookingController.getBookingById(bookingId);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(bookingResponse, response.getBody());

        verify(bookingService).getBookingById(bookingId);
    }

    @Test
    void createBooking_ShouldReturnCreatedBooking() {
        when(bookingService.createBooking(createBookingRequest))
                .thenReturn(bookingResponse);

        ResponseEntity<BookingResponseDto> response =
                bookingController.createBooking(createBookingRequest);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(bookingResponse, response.getBody());

        verify(bookingService).createBooking(createBookingRequest);
    }

    @Test
    void updateBooking_ShouldReturnUpdatedBooking() {
        Long bookingId = 1L;
        when(bookingService.updateBooking(bookingId, updateBookingRequest))
                .thenReturn(bookingResponse);

        ResponseEntity<BookingResponseDto> response =
                bookingController.updateBooking(bookingId, updateBookingRequest);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(bookingResponse, response.getBody());

        verify(bookingService)
                .updateBooking(bookingId, updateBookingRequest);
    }

    @Test
    void cancelBooking_ShouldReturnNoContent() {
        Long bookingId = 1L;
        doNothing().when(bookingService).cancelBooking(bookingId);

        ResponseEntity<Void> response =
                bookingController.cancelBooking(bookingId);

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());

        verify(bookingService).cancelBooking(bookingId);
    }
}