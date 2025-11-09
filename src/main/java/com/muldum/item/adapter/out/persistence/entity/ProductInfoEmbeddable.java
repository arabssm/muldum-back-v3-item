package com.muldum.item.adapter.out.persistence.entity;

import com.muldum.item.domain.enums.ItemSource;
import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ProductInfoEmbeddable {
    private String name;
    private String price;
    private Integer quantity;
    private String link;
    private String image;
    @Enumerated(EnumType.STRING)
    private ItemSource itemSource;
    private String description;
}
