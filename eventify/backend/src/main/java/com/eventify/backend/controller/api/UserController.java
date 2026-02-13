package com.eventify.backend.controller.api;

import com.eventify.backend.dto.notification.NotificationPreferencesDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(
        name = "User",
        description = "Настройка уведомлений пользователя"
)
@RequestMapping("/user")
@SecurityRequirement(name = "userAuth")
public interface UserController {

    @Operation(
            summary = "Получить настройки уведомлений"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Настройка уведомлений",
                    content = @Content(schema = @Schema(implementation = NotificationPreferencesDto.class))
            ),
            @ApiResponse(responseCode = "401", description = "Не авторизован")
    })
    @GetMapping("/notifications")
    ResponseEntity<NotificationPreferencesDto> getNotificationPreferences();

    @Operation(
            summary = "Обновить настройки уведомлений"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Настройки обновлены",
                    content = @Content(schema = @Schema(implementation = NotificationPreferencesDto.class))
            ),
            @ApiResponse(responseCode = "401", description = "Не авторизован"),
            @ApiResponse(responseCode = "404", description = "Настройки уведомлений не найдены")
    })
    @PutMapping("/notifications")
    ResponseEntity<NotificationPreferencesDto> updateNotificationPreferences(
            @Valid @RequestBody NotificationPreferencesDto request
    );

    @Operation(
            summary = "Отменить уведомления"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Настройки удалены"),
            @ApiResponse(responseCode = "401", description = "Не авторизован")
    })
    @DeleteMapping("/notifications")
    ResponseEntity<Void> deleteNotificationPreferences();

    @Operation(
            summary = "Инициировать привязку Telegram",
            description = "Возвращает ссылку для /start команды Telegram-бота"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Код для /start команды в боте",
                    content = @Content(mediaType = "text/plain")
            ),
            @ApiResponse(responseCode = "401", description = "Не авторизован")
    })
    @PostMapping("/telegram/link")
    ResponseEntity<String> linkTelegram();
}
