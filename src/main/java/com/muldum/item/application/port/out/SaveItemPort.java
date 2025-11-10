package com.muldum.item.application.port.out;

import com.muldum.item.domain.ItemRequest;

public interface SaveItemPort {
    ItemRequest saveItem(ItemRequest itemRequest);
}
