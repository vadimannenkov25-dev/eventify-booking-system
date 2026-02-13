package com.eventify.backend.controller.api;

import com.eventify.backend.dto.auth.AuthResponseDto;
import com.eventify.backend.dto.auth.LoginRequestDto;
import com.eventify.backend.dto.auth.RegisterRequestDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Tag(
        name = "Auth",
        description = "Аутентификация и регистрация"
)
@RequestMapping("/auth")
public interface AuthController {

    @Operation(
            summary = "Регистрация пользователя",
            description = "Создание нового пользователя"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Пользователь зарегистрирован",
                    content = @Content(schema = @Schema(implementation = AuthResponseDto.class))
            ),
            @ApiResponse(responseCode = "404", description = "Ошибка валидации логина или пароля")
    })
    @PostMapping("/register")
    ResponseEntity<AuthResponseDto> register(
            @Valid @RequestBody RegisterRequestDto request
            );

    @Operation(
            summary = "Вход в систему",
            description = "Аутентификация пользователя"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Успешный вход",
                    content = @Content(schema = @Schema(implementation = AuthResponseDto.class))
            ),
            @ApiResponse(responseCode = "401", description = "Неверное имя пользователя или пароль")
    })
    @PostMapping("/login")
    ResponseEntity<AuthResponseDto> login(
            @Valid @RequestBody LoginRequestDto request
            );
}
