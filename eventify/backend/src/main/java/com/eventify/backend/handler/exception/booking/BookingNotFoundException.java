package com.eventify.backend.handler.exception.booking;

import com.eventify.backend.handler.exception.NotFoundException;

public class BookingNotFoundException extends NotFoundException {
    public BookingNotFoundException(Long id) {
        super("BOOKING_NOT_FOUND", "Бронирование с id=" + id + " не найдено");
    }
}
