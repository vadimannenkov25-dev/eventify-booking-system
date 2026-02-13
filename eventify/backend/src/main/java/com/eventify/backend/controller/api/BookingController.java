package com.eventify.backend.controller.api;

import com.eventify.backend.dto.booking.BookingResponseDto;
import com.eventify.backend.dto.booking.CreateBookingRequestDto;
import com.eventify.backend.dto.booking.UpdateBookingRequestDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Bookings",
        description = "Операции с бронированиями"
)
@RequestMapping("/bookings")
@SecurityRequirement(name = "userAuth")
public interface BookingController {

    @Operation(
            summary = "Получить свои бронирования"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(
                            array = @ArraySchema(
                                    schema = @Schema(implementation = BookingResponseDto.class)
                            )
                    )
            ),
            @ApiResponse(responseCode = "401", description = "Не авторизован")
    })
    @GetMapping
    ResponseEntity<List<BookingResponseDto>> getMyBookings();

    @Operation(
            summary = "Получить бронирование по ID"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "OK",
                    content = @Content(schema = @Schema(implementation = BookingResponseDto.class))
            ),
            @ApiResponse(responseCode = "401", description = "Не авторизован"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён"),
            @ApiResponse(responseCode = "404", description = "Бронирование не найдено")
    })
    @GetMapping("/{id}")
    ResponseEntity<BookingResponseDto> getBookingById(
            @Parameter(description = "Идентификатор бронирования", required = true)
            @PathVariable Long id);

    @Operation(
            summary = "Создать бронирование"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "201",
                    description = "Created",
                    content = @Content(schema = @Schema(implementation = BookingResponseDto.class))
            ),
            @ApiResponse(responseCode = "401", description = "Не авторизован"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён"),
            @ApiResponse(responseCode = "404", description = "Бронирование не найдено")
    })
    @PostMapping
    ResponseEntity<BookingResponseDto> createBooking(
            @Parameter(description = "Данные для создания бронирования")
            @Valid @RequestBody CreateBookingRequestDto request
            );

    @Operation(
            summary = "Обновить бронирование"
    )
    @ApiResponses({
            @ApiResponse(
                    responseCode = "200",
                    description = "Updated",
                    content = @Content(schema = @Schema(implementation = BookingResponseDto.class))
            ),
            @ApiResponse(responseCode = "400", description = "Ошибка валидации"),
            @ApiResponse(responseCode = "401", description = "Не авторизован"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён"),
            @ApiResponse(responseCode = "404", description = "Бронирование не найдено")
    })
    @PutMapping("/{id}")
    ResponseEntity<BookingResponseDto> updateBooking(
            @Parameter(description = "Идентификатор бронирования", required = true)
            @PathVariable Long id,
            @Valid @RequestBody UpdateBookingRequestDto request
            );

    @Operation(
            summary = "Отменить бронирование"
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Бронирование отменено"),
            @ApiResponse(responseCode = "401", description = "Не авторизован"),
            @ApiResponse(responseCode = "403", description = "Доступ запрещён"),
            @ApiResponse(responseCode = "404", description = "Бронирование не найдено")
    })
    @DeleteMapping("/{id}")
    ResponseEntity<Void> cancelBooking(
            @Parameter(description = "Идентификатор бронирования", required = true)
            @PathVariable Long id
    );
}
