package com.eventify.backend.controller.impl;

import com.eventify.backend.dto.booking.PageableBookingResponseDto;
import com.eventify.backend.dto.event.EventCreateRequestDto;
import com.eventify.backend.dto.event.EventResponseDto;
import com.eventify.backend.dto.event.EventUpdateRequestDto;
import com.eventify.backend.dto.pageable.PageableDto;
import com.eventify.backend.service.BookingService;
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

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("AdminControllerImpl Unit Tests")
class AdminControllerImplTest {

    @Mock
    private EventService eventService;

    @Mock
    private BookingService bookingService;

    @InjectMocks
    private AdminControllerImpl adminController;

    private EventCreateRequestDto eventCreateRequest;
    private EventUpdateRequestDto eventUpdateRequest;
    private EventResponseDto eventResponse;
    private PageableBookingResponseDto pageableBookingResponse;

    @BeforeEach
    void setUp() {
        eventCreateRequest = EventCreateRequestDto.builder()
                .title("Test Event")
                .description("Test Description")
                .build();

        eventUpdateRequest = EventUpdateRequestDto.builder()
                .title("Updated Event")
                .description("Updated Description")
                .build();

        eventResponse = EventResponseDto.builder()
                .id(1L)
                .title("Test Event")
                .description("Test Description")
                .build();

        pageableBookingResponse = PageableBookingResponseDto.builder()
                .totalElements(10L)
                .totalPages(2)
                .build();
    }

    @Test
    void createEvent_ShouldCreateEventAndReturnCreatedStatus() {
        when(eventService.createEvent(any(EventCreateRequestDto.class)))
                .thenReturn(eventResponse);

        ResponseEntity<EventResponseDto> response = adminController.createEvent(eventCreateRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(eventResponse, response.getBody());
        verify(eventService, times(1)).createEvent(eventCreateRequest);
    }

    @Test
    void updateEvent_ShouldUpdateEventAndReturnOkStatus() {
        Long eventId = 1L;
        when(eventService.updateEvent(eq(eventId), any(EventUpdateRequestDto.class)))
                .thenReturn(eventResponse);

        ResponseEntity<EventResponseDto> response = adminController.updateEvent(eventId, eventUpdateRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(eventResponse, response.getBody());
        verify(eventService, times(1)).updateEvent(eventId, eventUpdateRequest);
    }

    @Test
    void deleteEvent_ShouldDeleteEventAndReturnNoContent() {
        Long eventId = 1L;
        doNothing().when(eventService).deleteEvent(eventId);

        ResponseEntity<Void> response = adminController.deleteEvent(eventId);

        assertNotNull(response);
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertNull(response.getBody());
        verify(eventService, times(1)).deleteEvent(eventId);
    }

    @Test
    void getAllBookings_ShouldReturnBookingsWithPagination() {
        Long eventId = 1L;
        Boolean unconfirmedOnly = true;
        String pageableJson = "{\"page\":0,\"size\":10,\"sort\":[\"id,asc\"]}";

        when(bookingService.getAllBookings(eq(eventId), eq(unconfirmedOnly), any(PageableDto.class)))
                .thenReturn(pageableBookingResponse);

        ResponseEntity<PageableBookingResponseDto> response =
                adminController.getAllBookings(eventId, unconfirmedOnly, pageableJson);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(pageableBookingResponse, response.getBody());
        verify(bookingService, times(1))
                .getAllBookings(eq(eventId), eq(unconfirmedOnly), any(PageableDto.class));
    }

    @Test
    void getAllBookings_ShouldHandleNullParameters() {
        String pageableJson = "{\"page\":0,\"size\":10}";

        when(bookingService.getAllBookings(isNull(), isNull(), any(PageableDto.class)))
                .thenReturn(pageableBookingResponse);

        ResponseEntity<PageableBookingResponseDto> response =
                adminController.getAllBookings(null, null, pageableJson);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(bookingService, times(1))
                .getAllBookings(isNull(), isNull(), any(PageableDto.class));
    }

    @Test
    void confirmBooking_ShouldConfirmBookingAndReturnNoContent() {
        Long bookingId = 1L;
        doNothing().when(bookingService).confirmBooking(bookingId);

        ResponseEntity<Void> response = adminController.confirmBooking(bookingId);

        assertNotNull(response);
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertNull(response.getBody());
        verify(bookingService, times(1)).confirmBooking(bookingId);
    }

    @Test
    void deleteBooking_ShouldDeleteBookingAndReturnNoContent() {
        Long bookingId = 1L;
        doNothing().when(bookingService).deleteBooking(bookingId);

        ResponseEntity<Void> response = adminController.deleteBooking(bookingId);

        assertNotNull(response);
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
        assertNull(response.getBody());
        verify(bookingService, times(1)).deleteBooking(bookingId);
    }
}