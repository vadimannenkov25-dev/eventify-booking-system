package com.eventify.backend.handler.exception.auth;

import com.eventify.backend.handler.exception.NotFoundException;

public class UserNotFoundException extends NotFoundException {
    public UserNotFoundException() {
        super("USER_NOT_FOUND", "Пользователь не найден");
    }
}
