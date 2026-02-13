package com.eventify.backend.dto.pageable;

import com.eventify.backend.handler.exception.booking.JsonParseException;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.ObjectMapper;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PageableDto {
    @NotNull(message = "page обязательно")
    @Min(value = 0, message = "page не может быть меньше 0")
    private Integer page;

    @NotNull(message = "size обязательно")
    @Min(value = 1, message = "size должен быть >= 1")
    private Integer size;

    private List<String> sort;

    private static final PageableDto DEFAULT = PageableDto.builder()
            .page(0)
            .size(10)
            .build();

    public static PageableDto fromJson(String json) {
        if (json == null || json.isBlank()) {
            return DEFAULT;
        }

        try {
            String decoded = URLDecoder.decode(json, StandardCharsets.UTF_8);
            return new ObjectMapper().readValue(decoded, PageableDto.class);
        } catch (RuntimeException e) {
            throw new JsonParseException(json, e);
        }
    }
}
