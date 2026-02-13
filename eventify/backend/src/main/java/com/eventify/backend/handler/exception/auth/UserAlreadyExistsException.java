package com.eventify.backend.handler.exception.auth;

import com.eventify.backend.handler.exception.ConflictException;

public class UserAlreadyExistsException extends ConflictException {
    public UserAlreadyExistsException() {
        super("USER_ALREADY_EXISTS", "Пользователь уже существует");
    }
}
