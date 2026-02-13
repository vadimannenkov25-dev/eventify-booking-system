package com.eventify.backend.dto.error;

import com.eventify.backend.dto.other.Level;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ErrorResponseDto {

    private String code;
    private Level level;
    private String message;
    private List<ErrorDetailDto> details;
}
