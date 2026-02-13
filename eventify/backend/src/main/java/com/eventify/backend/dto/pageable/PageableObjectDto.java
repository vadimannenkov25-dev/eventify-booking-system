package com.eventify.backend.dto.pageable;

import lombok.Data;
import org.springframework.data.domain.Pageable;

@Data
public class PageableObjectDto {

    private Long offset;
    private SortObjectDto sort;
    private Boolean paged;
    private Integer pageNumber;
    private Integer pageSize;
    private Boolean unpaged;

    public static PageableObjectDto from(Pageable pageable) {
        PageableObjectDto dto = new PageableObjectDto();

        dto.setOffset(pageable.getOffset());
        dto.setPaged(pageable.isPaged());
        dto.setUnpaged(pageable.isUnpaged());
        dto.setPageNumber(pageable.getPageNumber());
        dto.setPageSize(pageable.getPageSize());
        dto.setSort(SortObjectDto.from(pageable.getSort()));

        return dto;
    }
}
