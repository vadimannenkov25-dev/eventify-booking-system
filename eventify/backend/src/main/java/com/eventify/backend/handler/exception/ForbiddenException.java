package com.eventify.backend.handler.exception;

public abstract class ForbiddenException extends BusinessException {
    protected ForbiddenException(String code, String message) {
        super(code, message);
    }
}
