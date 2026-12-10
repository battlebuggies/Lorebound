package org.battlebuggies.lorebound.dto;

import org.springframework.data.domain.Page;

import java.util.List;

// What the frontend gets back for one page of results
public record PageResponse<T>(List<T> content, int page, int totalPages, long totalElements) {

    public static <T> PageResponse<T> from(Page<T> page) {
        return new PageResponse<>(
                page.getContent(),
                page.getNumber(),
                page.getTotalPages(),
                page.getTotalElements());
    }
}