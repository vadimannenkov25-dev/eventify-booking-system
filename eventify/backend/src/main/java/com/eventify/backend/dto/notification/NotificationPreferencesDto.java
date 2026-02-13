package com.eventify.backend.dto.notification;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class NotificationPreferencesDto {

    @NotNull
    private Boolean notifyNewEvents;

    @NotNull
    private Boolean notifyUpcoming;

    @Min(value = 1, message = "Минимум 1 час")
    @Max(value = 24, message = "Максимум 24 часа")
    private Integer notifyBeforeHours;
}
