package com.eventify.backend.handler.exception;

public abstract class NotFoundException extends BusinessException{

  protected NotFoundException(String code, String message) {
    super(code, message);
  }
}
