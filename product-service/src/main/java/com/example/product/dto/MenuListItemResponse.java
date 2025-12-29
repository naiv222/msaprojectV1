package com.example.product.dto;

import lombok.Builder;
import lombok.Getter;

@Getter @Builder
public class MenuListItemResponse {
    private Integer drinkId;
    private String name;
    private String category;
    private Integer price;
    private String imageUrl;
    private String description;
    private String temperature;
    private Boolean isNew;
    private Boolean available;
}
