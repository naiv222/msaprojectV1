package com.example.product.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "nutrition")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Nutrition {

    @Id
    @Column(name = "menu_code")
    private String menuCode;

    @MapsId
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "menu_code")
    private Menu menu;

    private Double calories;
    private Double sodium;
    private Double carbs;
    private Double sugars;
    private Double protein;
    private Double fat;

    @Column(name = "saturated_fat")
    private Double saturatedFat;

    private Double caffeine;
}
