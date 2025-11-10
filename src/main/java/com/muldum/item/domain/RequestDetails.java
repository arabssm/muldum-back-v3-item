package com.muldum.item.domain;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
@AllArgsConstructor
@Builder
public class RequestDetails {
    private final String reason;
    private final String deliveryInfo;
    private final String approvalNotes;
}