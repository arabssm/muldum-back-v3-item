package com.muldum.item.adapter.out.persistence;

import com.muldum.item.adapter.out.persistence.mapper.ItemMapper;
import com.muldum.item.adapter.out.persistence.repository.ItemRepository;
import com.muldum.item.application.port.out.LoadItemPort;
import com.muldum.item.application.port.out.SaveItemPort;
import com.muldum.item.domain.ItemRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class ItemPersistenceAdapter implements LoadItemPort, SaveItemPort {

    private final ItemRepository itemRepository;
    private final ItemMapper itemMapper;

    @Override
    public List<ItemRequest> findItemsByTeamId(Long teamId) {
        return itemRepository.findByTeamId(teamId).stream()
                .map(itemMapper::mapToDomainEntity)
                .collect(Collectors.toList());
    }

    @Override
    public ItemRequest saveItem(ItemRequest itemRequest) {
        return itemMapper.mapToDomainEntity(itemRepository.save(itemMapper.mapToJpaEntity(itemRequest)));
    }
}
