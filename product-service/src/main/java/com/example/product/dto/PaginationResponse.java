package com.example.product.dto;

import lombok.Builder;
import lombok.Getter;

@Getter @Builder
public class PaginationResponse {
    private int currentPage;
    private int totalPages;
    private long totalItems;
    private int itemsPerPage;
}
