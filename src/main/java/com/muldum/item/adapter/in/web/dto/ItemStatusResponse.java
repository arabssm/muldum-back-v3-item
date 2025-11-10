package com.muldum.item.adapter.in.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ItemStatusResponse {
    private String itemId;
    private String itemName;
    private String itemStatus;
    private String deliveryNumber;
}

