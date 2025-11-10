package com.muldum.item.adapter.in.web.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ItemResponse {
    private String status;
    private String message;

    public static ItemResponse success(String message) {
        return ItemResponse.builder()
                .status("SUCCESS")
                .message(message)
                .build();
    }
}
