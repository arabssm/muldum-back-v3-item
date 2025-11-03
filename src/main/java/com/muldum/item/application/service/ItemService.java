package com.muldum.item.application.service;

import com.muldum.item.application.port.in.ItemUseCase;
import com.muldum.item.application.port.out.ItemPort;
import com.muldum.item.domain.Item;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ItemService implements ItemUseCase {

    private final ItemPort itemPort;

    @Override
    public Item createItem(Item item) {
        return itemPort.save(item);
    }

    @Override
    public Optional<Item> findItemById(Long id) {
        return itemPort.findById(id);
    }

    @Override
    public Item updateItem(Item item) {
        return itemPort.update(item);
    }

    @Override
    public void deleteItem(Long id) {
        itemPort.deleteById(id);
    }
}
