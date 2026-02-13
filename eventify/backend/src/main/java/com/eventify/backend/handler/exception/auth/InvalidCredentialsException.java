package com.eventify.backend.handler.exception.auth;

import com.eventify.backend.handler.exception.UnauthorizedException;

public class InvalidCredentialsException extends UnauthorizedException {
    public InvalidCredentialsException() {
        super("INVALID_CREDENTIALS", "Неверный логин или пароль");
    }
}
