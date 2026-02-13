package com.eventify.backend.dto.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class EventResponseDto {

    private Long id;
    private String title;
    private String description;
    private OffsetDateTime dateTime;
    private Integer totalTickets;
    private Integer availableTickets;
    private String coverUrl;
}
