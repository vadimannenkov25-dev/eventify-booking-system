package com.eventify.backend.handler.exception.booking;

import com.eventify.backend.handler.exception.ConflictException;

public class BookingAlreadyConfirmedException extends ConflictException {
    public BookingAlreadyConfirmedException() {
        super("BOOKING_ALREADY_CONFIRMED", "Бронирование уже подтверждено");
    }
}
