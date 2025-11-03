package com.muldum.item.application.service;

import com.muldum.item.application.port.in.ItemUseCase;
import com.muldum.item.application.port.out.ItemPort;
import com.muldum.item.domain.Item;
import lombok.RequiredArgsConstructor;
import com.muldum.item.application.dto.ItemSearchCriteria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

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

    @Override
    public Page<Item> searchItems(ItemSearchCriteria criteria, Pageable pageable) {
        return itemPort.searchItems(criteria, pageable);
    }
}
