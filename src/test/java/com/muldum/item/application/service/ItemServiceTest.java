import com.muldum.item.application.dto.ItemSearchCriteria;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.Arrays;
import java.util.List;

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
                .status(ItemStatus.AVAILABLE)
                .category(ItemCategory.ELECTRONICS)
                .condition(ItemCondition.NEW)
                .location("Seoul")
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
                .status(ItemStatus.AVAILABLE)
                .category(ItemCategory.ELECTRONICS)
                .condition(ItemCondition.NEW)
                .location("Seoul")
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
                .status(ItemStatus.AVAILABLE)
                .category(ItemCategory.ELECTRONICS)
                .condition(ItemCondition.NEW)
                .location("Seoul")
                .build();
        Item updatedItem = Item.builder()
                .id(itemId)
                .name("updated item")
                .description("updated description")
                .price(20000.0)
                .imageUrl("updated.jpg")
                .ownerId(1L)
                .status(ItemStatus.SOLD)
                .category(ItemCategory.BOOKS)
                .condition(ItemCondition.USED)
                .location("Busan")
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
        verify(itemPort, times(1)).deleteById(itemId);
    }

    @Test
    void searchItems() {
        // given
        ItemSearchCriteria criteria = ItemSearchCriteria.builder()
                .name("test")
                .status(ItemStatus.AVAILABLE)
                .build();
        Pageable pageable = PageRequest.of(0, 10);
        List<Item> items = Arrays.asList(
                Item.builder().id(1L).name("test item 1").status(ItemStatus.AVAILABLE).build(),
                Item.builder().id(2L).name("test item 2").status(ItemStatus.AVAILABLE).build()
        );
        Page<Item> itemPage = new PageImpl<>(items, pageable, items.size());
        given(itemPort.searchItems(criteria, pageable)).willReturn(itemPage);

        // when
        Page<Item> result = itemService.searchItems(criteria, pageable);

        // then
        assertThat(result).isEqualTo(itemPage);
    }
}
