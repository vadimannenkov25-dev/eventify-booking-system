package com.eventify.backend.handler.exception;

public abstract class ConflictException extends BusinessException {
    protected ConflictException(String code, String message) {
        super(code, message);
    }
}
