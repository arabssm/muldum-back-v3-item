package com.muldum.item.application.service.student.query;

import com.muldum.item.adapter.in.web.dto.ItemStatusResponse;
import com.muldum.item.application.port.in.command.student.query.LoadStatusesQuery;
import com.muldum.item.application.port.in.usecase.student.query.LoadStatusesUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class LoadStatusesService implements LoadStatusesUseCase {

    @Override
    public List<ItemStatusResponse> findStatuses(LoadStatusesQuery query) {
        return Collections.emptyList();
    }
}

