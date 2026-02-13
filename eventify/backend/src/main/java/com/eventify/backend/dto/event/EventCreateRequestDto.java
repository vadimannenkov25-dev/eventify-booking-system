package com.eventify.backend.dto.event;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class EventCreateRequestDto {

    @NotBlank(message = "Название обязательно")
    @Size(max = 100, message = "Максимум 100 символов")
    private String title;

    private String description;

    private String coverUrl;

    @NotNull(message = "Дата мероприятия обязательна")
    @Future(message = "Дата мероприятия должна быть в будущем")
    private OffsetDateTime dateTime;

    @NotNull(message = "Количество билетов обязательно")
    @Min(value = 1, message = "Минимум 1 билет")
    private Integer totalTickets;
}
