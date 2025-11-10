package com.muldum.item.domain;

import com.muldum.item.domain.enums.ItemStatus;
import com.muldum.item.domain.enums.TeamType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter
@ToString
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
@Builder
public class ItemRequest {

    private final String id;
    private final Long teamId;
    private final UserId requesterUserId;
    private final ProductInfo productInfo;
    private final ItemStatus status;
    private final TeamType teamType;
    private final Integer rejectId;
    private final RequestDetails requestDetails;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;
    private final String deliveryNumber;

    public static ItemRequest of(Long teamId, UserId requesterUserId, ProductInfo productInfo, TeamType teamType, RequestDetails requestDetails) {
        return new ItemRequest(null, teamId, requesterUserId, productInfo, ItemStatus.INTEMP, teamType, null, requestDetails, LocalDateTime.now(), LocalDateTime.now(), null);
    }

    public ItemRequest changeItem(ProductInfo productInfo, RequestDetails requestDetails) {
        return new ItemRequest(this.id, this.teamId, this.requesterUserId, productInfo, this.status, this.teamType, this.rejectId, requestDetails, this.createdAt, LocalDateTime.now(), this.deliveryNumber);
    }

    public ItemRequest changeStatus(ItemStatus status) {
        return new ItemRequest(this.id, this.teamId, this.requesterUserId, this.productInfo, status, this.teamType, this.rejectId, this.requestDetails, this.createdAt, LocalDateTime.now(), this.deliveryNumber);
    }

    public ItemRequest reject(int rejectId, String approvalNotes) {
        RequestDetails newRequestDetails = new RequestDetails(this.requestDetails.getReason(), this.requestDetails.getDeliveryInfo(), approvalNotes);
        return new ItemRequest(this.id, this.teamId, this.requesterUserId, this.productInfo, ItemStatus.REJECTED, this.teamType, rejectId, newRequestDetails, this.createdAt, LocalDateTime.now(), this.deliveryNumber);
    }

    public ItemRequest approve() {
        return new ItemRequest(this.id, this.teamId, this.requesterUserId, this.productInfo, ItemStatus.APPROVED, this.teamType, this.rejectId, this.requestDetails, this.createdAt, LocalDateTime.now(), this.deliveryNumber);
    }

    public ItemRequest submit() {
        return new ItemRequest(this.id, this.teamId, this.requesterUserId, this.productInfo, ItemStatus.PENDING, this.teamType, this.rejectId, this.requestDetails, this.createdAt, LocalDateTime.now(), this.deliveryNumber);
    }

    public ItemRequest assignDeliveryNumber(String deliveryNumber) {
        return new ItemRequest(this.id, this.teamId, this.requesterUserId, this.productInfo, this.status, this.teamType, this.rejectId, this.requestDetails, this.createdAt, LocalDateTime.now(), deliveryNumber);
    }
}
