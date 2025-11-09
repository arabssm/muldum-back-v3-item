package com.muldum.item.adapter.out.persistence.entity;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Embeddable
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RequestDetailsEmbeddable {
    private String reason;
    private String deliveryInfo;
    private String approvalNotes;
}
