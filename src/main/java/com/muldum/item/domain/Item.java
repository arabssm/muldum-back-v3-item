package com.muldum.item.domain;

import java.time.LocalDateTime;

@Getter
@Builder
@AllArgsConstructor
public class Item {

    private Long id;
    private String name;
    private String description;
    private String imageUrl;
    private Double price;
    private Long ownerId;
    private ItemStatus status;
    private ItemCategory category;
    private ItemCondition condition;
    private String location;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
