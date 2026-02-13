package com.eventify.backend.dto.event;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class EventUpdateRequestDto {

    @Size(max = 100, message = "Максимум 100 символов")
    private String title;

    private String description;

    @Future(message = "Дата мероприятия должна быть в будущем")
    private OffsetDateTime dateTime;

    @Min(value = 1, message = "Минимум 1 билет")
    private Integer totalTickets;

    private String coverUrl;
}
