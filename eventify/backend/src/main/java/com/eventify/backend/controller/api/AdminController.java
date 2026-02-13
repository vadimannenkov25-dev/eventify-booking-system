package com.eventify.backend.controller.api;

import com.eventify.backend.dto.booking.PageableBookingResponseDto;
import com.eventify.backend.dto.event.EventCreateRequestDto;
import com.eventify.backend.dto.event.EventResponseDto;
import com.eventify.backend.dto.event.EventUpdateRequestDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/admin")
@Tag(
        name = "Admin",
        description = "Административные функции"
)
@SecurityRequirement(name = "bearerAuth")
public interface AdminController {

    @Operation(
            summary = "Создать мероприятие (Admin)",
            description = "Создание нового мероприятия. Доступно только администраторам."
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Мероприятие создано",
                    content = @Content(schema = @Schema(implementation = EventResponseDto.class))
            ),
            @ApiResponse(responseCode = "400", description = "Неверный запрос"),
            @ApiResponse(responseCode = "401", description = "Не авторизован"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён"),
            @ApiResponse(responseCode = "409", description = "Конфликт")
    })
    @PostMapping("/events")
    ResponseEntity<EventResponseDto> createEvent(
            @Valid @RequestBody EventCreateRequestDto request
            );

    @Operation(
            summary = "Обновить мероприятие (Admin)",
            description = "Обновление существующего мероприятия по ID"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Мероприятие обновлено",
                    content = @Content(schema = @Schema(implementation = EventResponseDto.class))
            ),
            @ApiResponse(responseCode = "400", description = "Неверный запрос"),
            @ApiResponse(responseCode = "401", description = "Не авторизован"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён"),
            @ApiResponse(responseCode = "404", description = "Ресурс не найден"),
            @ApiResponse(responseCode = "409", description = "Конфликт")
    })
    @PutMapping("/events/{id}")
    ResponseEntity<EventResponseDto> updateEvent(
            @Parameter(description = "Идентификатор мероприятия", required = true)
            @PathVariable Long id,
            @Valid @RequestBody EventUpdateRequestDto request
            );

    @Operation(
            summary = "Удалить мероприятие (Admin)",
            description = "Удаление мероприятия по ID"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Мероприятие удалено"),
            @ApiResponse(responseCode = "400", description = "Неверный запрос"),
            @ApiResponse(responseCode = "401", description = "Не авторизован"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён"),
            @ApiResponse(responseCode = "404", description = "Ресурс не найден"),
            @ApiResponse(responseCode = "409", description = "Конфликт")
    })
    @DeleteMapping("/events/{id}")
    ResponseEntity<Void> deleteEvent(
            @Parameter(description = "Идентификатор мероприятия", required = true)
            @PathVariable Long id
    );

    @Operation(
            summary = "Получить все бронирования (Admin)",
            description = "Получение списка бронирований с фильтрацией и пагинацией"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Страница с бронированиями",
                    content = @Content(schema = @Schema(implementation = PageableBookingResponseDto.class))
            ),
            @ApiResponse(responseCode = "401", description = "Не авторизован"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён")
    })
    @GetMapping("/bookings")
    ResponseEntity<PageableBookingResponseDto> getAllBookings(
            @Parameter(description = "Идентификатор мероприятия")
            @RequestParam(required = false) Long eventId,

            @Parameter(description = "Только неподтвержденные")
            @RequestParam(required = false) Boolean unconfirmedOnly,
            @Parameter(description = "Пагинация в Json")
            @RequestParam String pageable
            );

    @Operation(
            summary = "Подтвердить бронирование (Admin)",
            description = "Подтверждение бронирования по ID"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Бронирование подтверждено"),
            @ApiResponse(responseCode = "401", description = "Не авторизован"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён"),
            @ApiResponse(responseCode = "404", description = "Бронирование не найдено")
    })
    @PutMapping("/bookings/{id}/confirm")
    ResponseEntity<Void> confirmBooking(
            @Parameter(description = "Идентификатор бронирования", required = true)
            @PathVariable Long id
    );

    @Operation(
            summary = "Удалить бронирование (Admin)",
            description = "Удаление бронирования по ID"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Бронирование удалено"),
            @ApiResponse(responseCode = "401", description = "Не авторизован"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён"),
            @ApiResponse(responseCode = "404", description = "Бронирование не найдено")
    })
    @DeleteMapping("/bookings/{id}")
    ResponseEntity<Void> deleteBooking(
            @Parameter(description = "Идентификатор бронирования", required = true)
            @PathVariable Long id
    );
}
