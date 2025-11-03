package com.muldum.item.adapter.in.web;

import com.muldum.item.application.port.in.ItemUseCase;
import com.muldum.item.domain.Item;
import lombok.RequiredArgsConstructor;
import com.muldum.item.application.dto.ItemSearchCriteria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemUseCase itemUseCase;

    @PostMapping
    public ResponseEntity<Item> createItem(@RequestBody Item item) {
        Item createdItem = itemUseCase.createItem(item);
        return ResponseEntity.ok(createdItem);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Item> findItemById(@PathVariable Long id) {
        return itemUseCase.findItemById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Item> updateItem(@PathVariable Long id, @RequestBody Item item) {
        return itemUseCase.findItemById(id)
                .map(existingItem -> {
                    Item updatedItem = Item.builder()
                            .id(id)
                            .name(item.getName())
                            .description(item.getDescription())
                            .imageUrl(item.getImageUrl())
                            .price(item.getPrice())
                            .ownerId(item.getOwnerId())
                            .status(item.getStatus())
                            .category(item.getCategory())
                            .condition(item.getCondition())
                            .location(item.getLocation())
                            .createdAt(existingItem.getCreatedAt())
                            .build();
                    return ResponseEntity.ok(itemUseCase.updateItem(updatedItem));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteItem(@PathVariable Long id) {
        itemUseCase.deleteItem(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<Page<Item>> searchItems(
            ItemSearchCriteria criteria,
            Pageable pageable) {
        Page<Item> items = itemUseCase.searchItems(criteria, pageable);
        return ResponseEntity.ok(items);
    }
}
