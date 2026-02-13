package com.eventify.backend.handler.exception.bot;

import com.eventify.backend.handler.exception.BadRequestException;

public class BotUsernameException extends BadRequestException {
    public BotUsernameException() {
        super("BOT_USERNAME_MISSING", "Имя бота не задано");
    }
}
