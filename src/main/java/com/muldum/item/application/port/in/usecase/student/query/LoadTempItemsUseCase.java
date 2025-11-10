package com.muldum.item.application.port.in.usecase.student.query;

import com.muldum.item.adapter.in.web.dto.TempItemListResponse;
import com.muldum.item.application.port.in.command.student.query.LoadTempItemsQuery;

import java.util.List;

public interface LoadTempItemsUseCase {
    List<TempItemListResponse> findTempItems(LoadTempItemsQuery query);
}
