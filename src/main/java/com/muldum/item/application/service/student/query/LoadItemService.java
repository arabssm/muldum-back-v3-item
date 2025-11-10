package com.muldum.item.application.service.student.query;

import com.muldum.item.application.port.in.usecase.student.query.LoadItemUseCase;
import com.muldum.item.application.port.in.command.student.query.LoadItemsQuery;
import com.muldum.item.application.port.out.LoadItemPort;
import com.muldum.item.domain.ItemRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class LoadItemService implements LoadItemUseCase {

    private final LoadItemPort loadItemPort;

    @Override
    public List<ItemRequest> findItemsByTeam(LoadItemsQuery query) {
        return loadItemPort.findItemsByTeamId(query.getTeamId());
    }
}
