package com.example.product.controller;

import com.example.product.dto.MenuListResponse;
import com.example.product.service.MenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/menu/drinks")
@RequiredArgsConstructor
public class DrinkMenuController {
    private final MenuService menuService;

    @GetMapping
    public ApiResponse<MenuListResponse> getDrinks(
            @RequestParam(required = false) String category,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int limit
    ) {
        return ApiResponse.sucess(
                menuService.getDrinks(category, page, limit)
        );
    }
}
