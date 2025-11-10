package com.muldum.item.adapter.in.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TempItemRequest {
    private String itemName;
    private Integer itemCount;
    private Integer itemPrice; // Changed to Integer based on API spec example
    private String itemImage;
}
