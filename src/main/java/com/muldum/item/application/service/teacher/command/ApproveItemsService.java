package com.muldum.item.application.service.teacher.command;

import com.muldum.item.adapter.in.web.dto.ApproveItemRequest;
import com.muldum.item.adapter.in.web.dto.ItemActionResponse;
import com.muldum.item.application.port.in.command.teacher.command.ApproveItemsCommand;
import com.muldum.item.application.port.in.usecase.teacher.command.ApproveItemsUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ApproveItemsService implements ApproveItemsUseCase {

    @Override
    public ItemActionResponse approveItems(ApproveItemsCommand command) {
        List<ApproveItemRequest> requests = command.getRequests();
        int success = requests == null ? 0 : requests.size();
        return new ItemActionResponse(success, 0);
    }
}

