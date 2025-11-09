package com.muldum.item.application.port.in;

import com.muldum.item.domain.ItemRequest;
import java.util.List;

public interface LoadItemUseCase {
    List<ItemRequest> findItemsByTeam(LoadItemsQuery query);
}
