package com.example.product.service;

import com.example.product.dto.MenuListItemResponse;
import com.example.product.dto.MenuListResponse;
import com.example.product.dto.PaginationResponse;
import com.example.product.model.Menu;
import com.example.product.repository.MenuRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MenuService {
    private final MenuRepository menuRepository;

    public MenuListResponse getDrinks(
            String category,
            int page,
            int limit
    ) {
        PageRequest pageable = PageRequest.of(page - 1, limit);

        Page<Menu> result;

        if (category == null || category.equalsIgnoreCase("all")) {
            result = menuRepository.findByIsAvailableTrue(pageable);
        } else {
            result = menuRepository.findByCategoryAndIsAvailableTrue(category, pageable);
        }

        return MenuListResponse.builder()
                .items(
                        result.getContent().stream()
                                .map(this::toListItem)
                                .toList()
                )
                .pagination(
                        PaginationResponse.builder()
                                .currentPage(page)
                                .totalPages(result.getTotalPages())
                                .totalItems(result.getTotalElements())
                                .itemsPerPage(limit)
                                .build()
                )
                .build();
    }

    private MenuListItemResponse toListItem(Menu menu) {
        return MenuListItemResponse.builder()
                .drinkId(menu.getMenuCode())
                .name(menu.getMenuName())
                .category(menu.getCategory())
                .price(menu.getBasePrice())
                .imageUrl(null) //임시
                .description(menu.getDescription())
                .temperature(null) //임시
                .isNew(null) //임시
                .available(menu.getIsAvailable())
                .build();
    }

}
