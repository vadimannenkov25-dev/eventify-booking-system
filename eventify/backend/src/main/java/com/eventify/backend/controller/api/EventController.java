package com.eventify.backend.controller.api;

import com.eventify.backend.dto.event.EventResponseDto;
import com.eventify.backend.dto.event.PageableEventResponseDto;
import com.eventify.backend.dto.pageable.PageableDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;

@Tag(
        name = "Events",
        description = "Управление мероприятиями"
)
@RequestMapping("/events")
public interface EventController {

    @Operation(
            summary = "Получить список мероприятий"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Список мероприятий",
                    content = @Content(schema = @Schema(implementation = PageableEventResponseDto.class))
            ),
            @ApiResponse(responseCode = "400", description = "Неверный запрос"),
            @ApiResponse(responseCode = "401", description = "Не авторизован")

    })
    @GetMapping
    ResponseEntity<PageableEventResponseDto> getEvents(
            @Parameter(description = "Фильтр от даты")
            @RequestParam(required = false) OffsetDateTime from,

            @Parameter(description = "Фильтр до даты")
            @RequestParam(required = false) OffsetDateTime to,
            @Valid @ModelAttribute PageableDto pageable
            );

    @Operation(
            summary = "Получить мероприятие по ID"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Мероприятие",
                    content = @Content(schema = @Schema(implementation = EventResponseDto.class))
            ),
            @ApiResponse(responseCode = "400", description = "Неверный запрос"),
            @ApiResponse(responseCode = "404", description = "Ресурс не найден")
    })
    @GetMapping("/{id}")
    ResponseEntity<EventResponseDto> getEventById(
            @Parameter(description = "Идентификатор мероприятия", required = true)
            @PathVariable Long id
    );
}
