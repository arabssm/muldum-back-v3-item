package com.muldum.item.adapter.in.web.dto;

import com.muldum.item.domain.enums.ItemStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class TeacherItemResponse {
    private String itemId;
    private String studentName;
    private String teamName;
    private String itemName;
    private Integer itemPrice;
    private Integer itemCount;
    private String itemImage;
    private ItemStatus itemStatus;
}

