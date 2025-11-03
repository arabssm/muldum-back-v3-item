package com.muldum.item.adapter.out.persistence;

import com.muldum.item.application.port.out.ItemRepository;
import com.muldum.item.domain.Item;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ItemPersistenceAdapter implements com.muldum.item.application.port.out.ItemPort {

    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    public Item save(Item item) {
        ItemEntity itemEntity = itemMapper.toEntity(item);
        ItemEntity savedItemEntity = itemRepository.save(itemEntity);
        return itemMapper.toDomain(savedItemEntity);
    }

    public Optional<Item> findById(Long id) {
        return itemRepository.findById(id).map(itemMapper::toDomain);
    }

    @Override
    public Item update(Item item) {
        ItemEntity itemEntity = itemMapper.toEntity(item);
        ItemEntity updatedItemEntity = itemRepository.save(itemEntity);
        return itemMapper.toDomain(updatedItemEntity);
    }

    @Override
    public void deleteById(Long id) {
        itemRepository.deleteById(id);
    }
}
