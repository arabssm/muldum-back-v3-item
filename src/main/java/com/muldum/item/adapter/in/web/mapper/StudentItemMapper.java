package com.muldum.item.adapter.in.web.mapper;

import com.muldum.item.adapter.in.web.dto.ItemListResponse;
import com.muldum.item.adapter.in.web.dto.TempItemRequest;
import com.muldum.item.application.port.in.command.student.command.CreateTempItemRequestCommand;
import com.muldum.item.application.port.in.command.student.command.DeleteTempItemCommand;
import com.muldum.item.application.port.in.command.student.command.FinalSubmitCommand;
import com.muldum.item.application.port.in.command.student.command.UpdateTempItemCommand;
import com.muldum.item.application.port.in.command.student.query.*;
import com.muldum.item.domain.ItemRequest;
import com.muldum.item.domain.UserId;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class StudentItemMapper {

    public LoadItemsQuery toLoadItemsQuery(Long teamId) {
        return new LoadItemsQuery(teamId);
    }

    public List<ItemListResponse> toItemListResponses(List<ItemRequest> itemRequests) {
        return itemRequests.stream()
                .map(item -> ItemListResponse.of(
                        item.getId(),
                        item.getProductInfo().getName(),
                        item.getProductInfo().getPrice(),
                        item.getProductInfo().getQuantity(),
                        item.getStatus()))
                .collect(Collectors.toList());
    }

    public CreateTempItemRequestCommand toCreateTempItemRequestCommand(
            Long userId,
            TempItemRequest request
    ) {
        return CreateTempItemRequestCommand.builder()
                .requesterUserId(new UserId(userId))
                .itemName(request.getItemName())
                .itemCount(request.getItemCount())
                .itemPrice(request.getItemPrice())
                .itemImage(request.getItemImage())
                .build();
    }

    public PreviewProductCommand toPreviewProductCommand(String productLink) {
        return PreviewProductCommand.builder()
                .productLink(productLink)
                .build();
    }

    public LoadTempItemsQuery toLoadTempItemsQuery(Long teamId) {
        return LoadTempItemsQuery.builder()
                .teamId(teamId)
                .build();
    }

    public DeleteTempItemCommand toDeleteTempItemCommand(Long userId, String itemId) {
        return DeleteTempItemCommand.builder()
                .itemId(itemId)
                .requesterUserId(new UserId(userId))
                .build();
    }

    public UpdateTempItemCommand toUpdateTempItemCommand(
            Long userId,
            String itemId,
            TempItemRequest request
    ) {
        return UpdateTempItemCommand.builder()
                .itemId(itemId)
                .requesterUserId(new UserId(userId))
                .itemName(request.getItemName())
                .itemCount(request.getItemCount())
                .itemPrice(request.getItemPrice())
                .itemImage(request.getItemImage())
                .build();
    }

    public FinalSubmitCommand toFinalSubmitCommand(Long userId, Long teamId) {
        return FinalSubmitCommand.builder()
                .requesterUserId(new UserId(userId))
                .teamId(teamId)
                .build();
    }

    public LoadStatusesQuery toLoadStatusesQuery(Long userId) {
        return LoadStatusesQuery.builder()
                .requesterUserId(userId)
                .build();
    }

    public LoadUsedBudgetQuery toLoadUsedBudgetQuery(Long teamId) {
        return LoadUsedBudgetQuery.builder()
                .teamId(teamId)
                .build();
    }
}

