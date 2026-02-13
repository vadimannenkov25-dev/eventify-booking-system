package com.eventify.backend.handler;

import com.eventify.backend.dto.error.ErrorDetailDto;
import com.eventify.backend.dto.error.ErrorResponseDto;
import com.eventify.backend.dto.other.Level;
import com.eventify.backend.handler.exception.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    // 400 - ошибки валидации DTO
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponseDto> handleValidation(MethodArgumentNotValidException ex) {
        List<ErrorDetailDto> details = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(this::toDetail)
                .toList();

        ErrorResponseDto response = new ErrorResponseDto(
                "VALIDATION_FAILED",
                Level.ERROR,
                "Некоторые поля заполнены неверно",
                details
        );

        return ResponseEntity.badRequest().body(response);
    }

    // 400 - бизнес-ошибки
    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponseDto> handleBadRequest(
            BadRequestException ex
    ) {
        return ResponseEntity.badRequest().body(toResponse(ex));
    }

    // 401 - не авторизован
    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<ErrorResponseDto> handleUnauthorized(
            UnauthorizedException ex
    ) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(toResponse(ex));
    }

    // 403 - доступ запрещён
    @ExceptionHandler({
            ForbiddenException.class,
            AccessDeniedException.class
    })
    public ResponseEntity<ErrorResponseDto> handleForbidden(
            RuntimeException ex
    ) {
        ErrorResponseDto response = new ErrorResponseDto(
                "ACCESS_DENIED",
                Level.ERROR,
                "Доступ запрещён",
                null
        );

        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(response);
    }

    // 404 - не найдено
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponseDto> handleNotFound(
            NotFoundException ex
    ) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(toResponse(ex));
    }

    // 409 - конфликт
    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ErrorResponseDto> handleConflict(
            ConflictException ex
    ) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(toResponse(ex));
    }

    //500 - остальное
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponseDto> handleOther(Exception ex) {
        log.error("Unhandled exception", ex);

        ErrorResponseDto response = new ErrorResponseDto(
                "INTERNAL_ERROR",
                Level.ERROR,
                "Внутренняя ошибка сервера",
                null
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
    }

    private ErrorResponseDto toResponse(BusinessException ex) {
        return new ErrorResponseDto(
                ex.getCode(),
                Level.ERROR,
                ex.getMessage(),
                null
        );
    }

    private ErrorDetailDto toDetail(FieldError error) {
        return new ErrorDetailDto(
                error.getField(),
                error.getDefaultMessage()
        );
    }
}
