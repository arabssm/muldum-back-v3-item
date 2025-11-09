package com.muldum.item.adapter.in.web.dto;

import com.muldum.item.domain.enums.ItemStatus;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor(access = AccessLevel.PRIVATE)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class ItemListResponse {
    private String itemId;
    private String itemName;
    private String itemPrice;
    private Integer itemCount;
    private String itemImage;
    private ItemStatus itemStatus;

    public static ItemListResponse of(String itemId, String itemName, String itemPrice, Integer itemCount, String itemImage, ItemStatus itemStatus) {
        return new ItemListResponse(itemId, itemName, itemPrice, itemCount, itemImage, itemStatus);
    }
}
