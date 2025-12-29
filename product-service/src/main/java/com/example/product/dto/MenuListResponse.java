package com.example.product.dto;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter @Builder
public class MenuListResponse {
    private List<MenuListItemResponse> items;
    private PaginationResponse pagination;
}
