package com.eventify.backend.dto.booking;

import com.eventify.backend.dto.pageable.PageableObjectDto;
import com.eventify.backend.dto.pageable.SortObjectDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class PageableBookingResponseDto {

    private List<BookingResponseDto> content;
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

    public static PageableBookingResponseDto from(Page<BookingResponseDto> page) {
        PageableBookingResponseDto dto = new PageableBookingResponseDto();

        dto.setContent(page.getContent());
        dto.setLast(page.isLast());
        dto.setFirst(page.isFirst());
        dto.setTotalElements(page.getTotalElements());
        dto.setTotalPages(page.getTotalPages());
        dto.setSize(page.getSize());
        dto.setNumber(page.getNumber());
        dto.setNumberOfElements(page.getNumberOfElements());
        dto.setEmpty(page.isEmpty());

        dto.setSort(SortObjectDto.from(page.getSort()));
        dto.setPageable(PageableObjectDto.from(page.getPageable()));

        return dto;
    }
}
