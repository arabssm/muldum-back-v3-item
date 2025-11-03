package com.muldum.item.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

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

}
