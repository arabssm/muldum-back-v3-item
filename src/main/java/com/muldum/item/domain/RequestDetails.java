package com.muldum.item.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter
@ToString
@AllArgsConstructor
public class RequestDetails {
    private final String reason;
    private final String deliveryInfo;
    private final String approvalNotes;
}