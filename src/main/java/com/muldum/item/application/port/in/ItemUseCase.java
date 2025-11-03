package com.muldum.item.application.port.in;

import com.muldum.item.domain.Item;

import java.util.Optional;

import com.muldum.item.application.dto.ItemSearchCriteria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ItemUseCase {

    Item createItem(Item item);

    Optional<Item> findItemById(Long id);

    Item updateItem(Item item);

    void deleteItem(Long id);

    Page<Item> searchItems(ItemSearchCriteria criteria, Pageable pageable);
}
