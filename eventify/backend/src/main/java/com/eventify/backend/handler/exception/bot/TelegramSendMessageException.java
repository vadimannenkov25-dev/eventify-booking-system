package com.eventify.backend.handler.exception.bot;

import com.eventify.backend.handler.exception.BadRequestException;

public class TelegramSendMessageException extends BadRequestException {
    public TelegramSendMessageException() {
        super("MESSAGE_NON_SEND", "Ошибка отправки сообщения");
    }
}
