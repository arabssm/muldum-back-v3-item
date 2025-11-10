package com.muldum.item.application.port.in.usecase.student.query;

import com.muldum.item.application.port.in.command.student.query.LoadItemsQuery;
import com.muldum.item.domain.ItemRequest;
import java.util.List;

public interface LoadItemUseCase {
    List<ItemRequest> findItemsByTeam(LoadItemsQuery query);
}
