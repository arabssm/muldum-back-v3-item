package com.muldum.item.application.port.in;

import com.muldum.item.domain.ItemRequest;

public interface CreateItemRequestUseCase {
    ItemRequest createItemRequest(CreateItemRequestCommand command);
}
