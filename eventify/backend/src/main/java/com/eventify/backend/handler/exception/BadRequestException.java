package com.eventify.backend.handler.exception;

public abstract class BadRequestException extends BusinessException{
    protected BadRequestException(String code, String message) {
        super(code, message);
    }
}
