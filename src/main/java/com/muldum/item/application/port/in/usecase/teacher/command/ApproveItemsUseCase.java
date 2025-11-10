package com.muldum.item.application.port.in.usecase.teacher.command;

import com.muldum.item.adapter.in.web.dto.ItemActionResponse;
import com.muldum.item.application.port.in.command.teacher.command.CreateItemRequestCommand;
import com.muldum.item.application.port.in.command.teacher.command.ApproveItemsCommand;
import com.muldum.item.domain.ItemRequest;

public interface ApproveItemsUseCase {
    ItemActionResponse approveItems(ApproveItemsCommand command);

    interface CreateItemRequestUseCase {
        ItemRequest createItemRequest(CreateItemRequestCommand command);
    }
}

