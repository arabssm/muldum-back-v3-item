package com.muldum.item.adapter.out.persistence.mapper;

import com.muldum.item.adapter.out.persistence.entity.ItemJpaEntity;
import com.muldum.item.adapter.out.persistence.entity.ProductInfoEmbeddable;
import com.muldum.item.adapter.out.persistence.entity.RequestDetailsEmbeddable;
import com.muldum.item.domain.ItemRequest;
import com.muldum.item.domain.ProductInfo;
import com.muldum.item.domain.RequestDetails;
import com.muldum.item.domain.UserId;
import org.springframework.stereotype.Component;

@Component
public class ItemMapper {

    public ItemRequest mapToDomainEntity(ItemJpaEntity itemJpaEntity) {
        ProductInfoEmbeddable productInfoJpa = itemJpaEntity.getProductInfo();
        RequestDetailsEmbeddable requestDetailsJpa = itemJpaEntity.getRequestDetails();

        return new ItemRequest(
                itemJpaEntity.getId(),
                itemJpaEntity.getTeamId(),
                new UserId(itemJpaEntity.getRequestUserId()),
                new ProductInfo(
                        productInfoJpa.getName(),
                        productInfoJpa.getPrice(),
                        productInfoJpa.getQuantity(),
                        productInfoJpa.getLink(),
                        productInfoJpa.getImage(),
                        productInfoJpa.getItemSource(),
                        productInfoJpa.getDescription()
                ),
                itemJpaEntity.getStatus(),
                itemJpaEntity.getTeamType(),
                itemJpaEntity.getRejectId(),
                new RequestDetails(
                        requestDetailsJpa != null ? requestDetailsJpa.getReason() : null,
                        requestDetailsJpa != null ? requestDetailsJpa.getDeliveryInfo() : null,
                        requestDetailsJpa != null ? requestDetailsJpa.getApprovalNotes() : null
                ),
                itemJpaEntity.getCreatedAt(),
                itemJpaEntity.getUpdatedAt(),
                itemJpaEntity.getDeliveryNumber()
        );
    }

    public ItemJpaEntity mapToJpaEntity(ItemRequest itemRequest) {
        ProductInfo productInfo = itemRequest.getProductInfo();
        RequestDetails requestDetails = itemRequest.getRequestDetails();

        return new ItemJpaEntity(
                itemRequest.getId(),
                itemRequest.getTeamId(),
                itemRequest.getRequestUserId().getValue(),
                new ProductInfoEmbeddable(
                        productInfo.getName(),
                        productInfo.getPrice(),
                        productInfo.getQuantity(),
                        productInfo.getLink(),
                        productInfo.getImage(),
                        productInfo.getItemSource(),
                        productInfo.getDescription()
                ),
                itemRequest.getStatus(),
                itemRequest.getTeamType(),
                itemRequest.getRejectId(),
                new RequestDetailsEmbeddable(
                        requestDetails != null ? requestDetails.getReason() : null,
                        requestDetails != null ? requestDetails.getDeliveryInfo() : null,
                        requestDetails != null ? requestDetails.getApprovalNotes() : null
                ),
                itemRequest.getCreatedAt(),
                itemRequest.getUpdatedAt(),
                itemRequest.getDeliveryNumber()
        );
    }
}
