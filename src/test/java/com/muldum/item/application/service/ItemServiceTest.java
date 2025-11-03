package com.muldum.item.application.service;

import com.muldum.item.application.port.out.ItemPort;
import com.muldum.item.domain.Item;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class ItemServiceTest {

    @InjectMocks
    private ItemService itemService;

    @Mock
    private ItemPort itemPort;

    @Test
    void createItem() {
        // given
        Item item = Item.builder()
                .name("test item")
                .description("test description")
                .price(10000.0)
                .imageUrl("test.jpg")
                .ownerId(1L)
                .build();
        given(itemPort.save(any(Item.class))).willReturn(item);

        // when
        Item createdItem = itemService.createItem(item);

        // then
        assertThat(createdItem).isEqualTo(item);
    }

    @Test
    void findItemById() {
        // given
        Long itemId = 1L;
        Item item = Item.builder()
                .id(itemId)
                .name("test item")
                .description("test description")
                .price(10000.0)
                .imageUrl("test.jpg")
                .ownerId(1L)
                .build();
        given(itemPort.findById(itemId)).willReturn(Optional.of(item));

        // when
        Optional<Item> foundItem = itemService.findItemById(itemId);

        // then
        assertThat(foundItem).isPresent();
        assertThat(foundItem.get()).isEqualTo(item);
    }

    @Test
    void updateItem() {
        // given
        Long itemId = 1L;
        Item existingItem = Item.builder()
                .id(itemId)
                .name("existing item")
                .description("existing description")
                .price(10000.0)
                .imageUrl("existing.jpg")
                .ownerId(1L)
                .build();
        Item updatedItem = Item.builder()
                .id(itemId)
                .name("updated item")
                .description("updated description")
                .price(20000.0)
                .imageUrl("updated.jpg")
                .ownerId(1L)
                .build();
        given(itemPort.update(any(Item.class))).willReturn(updatedItem);

        // when
        Item result = itemService.updateItem(updatedItem);

        // then
        assertThat(result).isEqualTo(updatedItem);
    }

    @Test
    void deleteItem() {
        // given
        Long itemId = 1L;

        // when
        itemService.deleteItem(itemId);

        // then
        // verify that itemPort.deleteById was called with itemId
        verify(itemPort, times(1)).deleteById(itemId);
    }
}
