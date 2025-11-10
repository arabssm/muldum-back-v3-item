package com.muldum.item.domain;

import com.muldum.item.domain.enums.ItemSource;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
@AllArgsConstructor
@Builder
public class ProductInfo {
    private final String name;
    private final String price;
    private final Integer quantity;
    private final String link;
    private final ItemSource itemSource;
    private final String description;
}
