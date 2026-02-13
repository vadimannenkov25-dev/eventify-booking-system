package com.eventify.backend.dto.pageable;

import lombok.Data;
import org.springframework.data.domain.Sort;

@Data
public class SortObjectDto {

    private Boolean empty;
    private Boolean sorted;
    private Boolean unsorted;

    public static SortObjectDto from(Sort sort) {
        SortObjectDto dto = new SortObjectDto();

        dto.setEmpty(sort.isEmpty());
        dto.setSorted(sort.isSorted());
        dto.setUnsorted(sort.isUnsorted());

        return dto;
    }
}
