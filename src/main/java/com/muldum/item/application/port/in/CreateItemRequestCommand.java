package com.muldum.item.application.port.in;

import com.muldum.item.domain.ProductInfo;
import com.muldum.item.domain.UserId;
import com.muldum.item.domain.enums.ItemSource;
import com.muldum.item.domain.enums.ItemStatus;

public record CreateItemRequestCommand(
        Long name,
        Long teamId,
        UserId requestUserId,
        Integer quantity,
        String price,
        String productLink,
        ItemSource itemSource,
        String description
) { }

//private String productName;
//private String quantity;
//private String price;
//private String productLink;
//private String reason;

//private String name;
//private Integer quantity;
//private String price;
//private String link;
//private ItemSource itemSource;
//private String description;