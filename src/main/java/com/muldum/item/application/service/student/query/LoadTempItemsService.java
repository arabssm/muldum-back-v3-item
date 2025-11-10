package com.muldum.item.application.service.student.query;

import com.muldum.item.adapter.in.web.dto.TempItemListResponse;
import com.muldum.item.application.port.in.command.student.query.LoadTempItemsQuery;
import com.muldum.item.application.port.in.usecase.student.query.LoadTempItemsUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class LoadTempItemsService implements LoadTempItemsUseCase {

    @Override
    public List<TempItemListResponse> findTempItems(LoadTempItemsQuery query) {
        return Collections.emptyList();
    }
}

