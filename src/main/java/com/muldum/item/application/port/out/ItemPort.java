package com.muldum.item.application.port.out;

import com.muldum.item.domain.Item;

import java.util.Optional;

public interface ItemPort {

    Item save(Item item);

    Optional<Item> findById(Long id);

    Item update(Item item);

    void deleteById(Long id);
}
