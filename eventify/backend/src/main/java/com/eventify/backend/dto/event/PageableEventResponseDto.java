package com.eventify.backend.dto.event;

import com.eventify.backend.dto.pageable.PageableObjectDto;
import com.eventify.backend.dto.pageable.SortObjectDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.List;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Data
public class PageableEventResponseDto {

    private List<EventResponseDto> content;
    private PageableObjectDto pageable;
    private Boolean last;
    private Long totalElements;
    private Integer totalPages;
    private Integer size;
    private Integer number;
    private SortObjectDto sort;
    private Boolean first;
    private Integer numberOfElements;
    private Boolean empty;

    public static PageableEventResponseDto from(Page<EventResponseDto> page) {
        PageableEventResponseDto dto = new PageableEventResponseDto();

        dto.setContent(page.getContent());
        dto.setPageable(PageableObjectDto.from(page.getPageable()));
        dto.setLast(page.isLast());
        dto.setTotalElements(page.getTotalElements());
        dto.setTotalPages(page.getTotalPages());
        dto.setSize(page.getSize());
        dto.setNumber(page.getNumber());
        dto.setSort(SortObjectDto.from(page.getSort()));
        dto.setFirst(page.isFirst());
        dto.setNumberOfElements(page.getNumberOfElements());
        dto.setEmpty(page.isEmpty());

        return dto;
    }
}
