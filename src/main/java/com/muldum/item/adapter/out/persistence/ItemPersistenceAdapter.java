package com.muldum.item.adapter.out.persistence;

import com.muldum.item.application.port.out.ItemRepository;
import com.muldum.item.domain.Item;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import com.muldum.item.application.dto.ItemSearchCriteria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;

import java.util.ArrayList;
import java.util.List;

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

    @Override
    public Page<Item> searchItems(ItemSearchCriteria criteria, Pageable pageable) {
        Specification<ItemEntity> specification = (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (criteria.getName() != null && !criteria.getName().isEmpty()) {
                predicates.add(criteriaBuilder.like(root.get("name"), "%" + criteria.getName() + "%"));
            }
            if (criteria.getStatus() != null) {
                predicates.add(criteriaBuilder.equal(root.get("status"), criteria.getStatus()));
            }
            if (criteria.getCategory() != null) {
                predicates.add(criteriaBuilder.equal(root.get("category"), criteria.getCategory()));
            }
            if (criteria.getCondition() != null) {
                predicates.add(criteriaBuilder.equal(root.get("condition"), criteria.getCondition()));
            }
            if (criteria.getLocation() != null && !criteria.getLocation().isEmpty()) {
                predicates.add(criteriaBuilder.like(root.get("location"), "%" + criteria.getLocation() + "%"));
            }
            if (criteria.getMinPrice() != null) {
                predicates.add(criteriaBuilder.greaterThanOrEqualTo(root.get("price"), criteria.getMinPrice()));
            }
            if (criteria.getMaxPrice() != null) {
                predicates.add(criteriaBuilder.lessThanOrEqualTo(root.get("price"), criteria.getMaxPrice()));
            }
            if (criteria.getOwnerId() != null) {
                predicates.add(criteriaBuilder.equal(root.get("ownerId"), criteria.getOwnerId()));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };

        return itemRepository.findAll(specification, pageable).map(itemMapper::toDomain);
    }
}
