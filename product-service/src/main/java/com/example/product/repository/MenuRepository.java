package com.example.product.repository;


import com.example.product.model.Menu;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MenuRepository extends JpaRepository<Menu, Integer> {
    Page<Menu> findByIsAvailableTrue(Pageable pageable);
    Page<Menu> findByCategoryAndIsAvailableTrue(String category, Pageable pageable);
}