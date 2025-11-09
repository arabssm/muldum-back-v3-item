package com.muldum.item.adapter.in.web.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TempItemRequest {
    private String productName;
    private String quantity;
    private String price;
    private String productLink;
    private String reason;
}
