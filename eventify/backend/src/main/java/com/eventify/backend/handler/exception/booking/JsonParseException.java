package com.eventify.backend.handler.exception.booking;

import com.eventify.backend.handler.exception.BadRequestException;

public class JsonParseException extends BadRequestException {
    public JsonParseException(String invalidJson, Throwable cause) {
        super("JSON_PARSE_ERROR", "Неверный формат параметров пагинации");
    }
}
