package com.muldum.item.application.port.in.usecase.student.query;

import com.muldum.item.adapter.in.web.dto.ItemStatusResponse;
import com.muldum.item.application.port.in.command.student.query.LoadStatusesQuery;

import java.util.List;

public interface LoadStatusesUseCase {
    List<ItemStatusResponse> findStatuses(LoadStatusesQuery query);
}

