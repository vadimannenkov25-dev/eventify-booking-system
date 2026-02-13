package com.eventify.backend.handler.exception;

public abstract class UnauthorizedException extends BusinessException {
    protected UnauthorizedException(String code, String message) {
        super(code, message);
    }
}
