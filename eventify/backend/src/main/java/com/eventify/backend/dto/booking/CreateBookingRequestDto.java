package com.eventify.backend.dto.booking;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class CreateBookingRequestDto {

    @NotNull(message = "eventId обязателен")
    private Long eventId;

    @NotNull(message = "ticketCount обязателен")
    @Min(value = 1, message = "Минимум 1 билет")
    private Integer ticketCount;
}
