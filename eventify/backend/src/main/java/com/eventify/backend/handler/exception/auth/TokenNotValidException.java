package com.eventify.backend.handler.exception.auth;

import com.eventify.backend.handler.exception.UnauthorizedException;

public class TokenNotValidException extends UnauthorizedException {
    public TokenNotValidException() {
        super("TOKEN_NOT_VALID", "Токен не действителен");
    }
}
