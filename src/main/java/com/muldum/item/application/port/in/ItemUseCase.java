package com.muldum.item.application.port.in;

import com.muldum.item.domain.Item;

import java.util.Optional;

public interface ItemUseCase {

    Item createItem(Item item);

    Optional<Item> findItemById(Long id);
}
