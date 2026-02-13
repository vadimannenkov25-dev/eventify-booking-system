package com.eventify.backend.handler.exception.bot;

import com.eventify.backend.handler.exception.BadRequestException;

public class InvalidTokenException extends BadRequestException {
    public InvalidTokenException() {
        super("INVALID_TOKEN", "Токен недействителен");
    }
}
