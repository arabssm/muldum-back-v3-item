package com.muldum.item.adapter.in.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TempItemListResponse {
    private String itemId;
    private String itemName;
    private Integer itemPrice;
    private Integer itemCount;
    private String itemImage;
}

