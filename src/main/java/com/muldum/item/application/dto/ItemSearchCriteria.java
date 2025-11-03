package com.muldum.item.application.dto;

import com.muldum.item.domain.ItemCategory;
import com.muldum.item.domain.ItemCondition;
import com.muldum.item.domain.ItemStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ItemSearchCriteria {
    private String name;
    private ItemStatus status;
    private ItemCategory category;
    private ItemCondition condition;
    private String location;
    private Double minPrice;
    private Double maxPrice;
    private Long ownerId;
}
