package com.muldum.item.application.port.out;

import com.muldum.item.domain.Item;

import java.util.Optional;

import com.muldum.item.application.dto.ItemSearchCriteria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ItemPort {

    Item save(Item item);

    Optional<Item> findById(Long id);

    Item update(Item item);

    void deleteById(Long id);

    Page<Item> searchItems(ItemSearchCriteria criteria, Pageable pageable);
}
