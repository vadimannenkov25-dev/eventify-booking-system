package com.eventify.backend.dto.booking;

import com.eventify.backend.dto.event.EventResponseDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.OffsetDateTime;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookingResponseDto {

    private Long id;
    private EventResponseDto event;
    private String customerEmail;
    private Integer ticketCount;
    private OffsetDateTime createdAt;
    private OffsetDateTime expiryTime;
    private Boolean confirmed;
    private String timezone;
}
