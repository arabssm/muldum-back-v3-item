package com.muldum.item.adapter.out.persistence;

import com.muldum.item.domain.Item;
import org.springframework.stereotype.Component;

@Component
public class ItemMapper {

    public Item toDomain(ItemEntity itemEntity) {
        return Item.builder()
                .id(itemEntity.getId())
                .name(itemEntity.getName())
                .description(itemEntity.getDescription())
                .imageUrl(itemEntity.getImageUrl())
                .price(itemEntity.getPrice())
                .ownerId(itemEntity.getOwnerId())
                .status(itemEntity.getStatus())
                .category(itemEntity.getCategory())
                .condition(itemEntity.getCondition())
                .location(itemEntity.getLocation())
                .createdAt(itemEntity.getCreatedAt())
                .updatedAt(itemEntity.getUpdatedAt())
                .build();
    }

    public ItemEntity toEntity(Item item) {
        return ItemEntity.builder()
                .id(item.getId())
                .name(item.getName())
                .description(item.getDescription())
                .imageUrl(item.getImageUrl())
                .price(item.getPrice())
                .ownerId(item.getOwnerId())
                .status(item.getStatus())
                .category(item.getCategory())
                .condition(item.getCondition())
                .location(item.getLocation())
                .createdAt(item.getCreatedAt())
                .updatedAt(item.getUpdatedAt())
                .build();
    }
}
