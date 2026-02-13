package com.eventify.backend.handler.exception.bot;

import com.eventify.backend.handler.exception.BadRequestException;

public class ExpiredTokenException extends BadRequestException {
    public ExpiredTokenException() {
        super("EXPIRED_TOKEN", "Токен истёк");
    }
}
