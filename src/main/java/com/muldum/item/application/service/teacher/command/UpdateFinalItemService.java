package com.muldum.item.application.service.teacher.command;

import com.muldum.item.adapter.in.web.dto.ItemActionResponse;
import com.muldum.item.application.port.in.command.teacher.command.UpdateFinalItemCommand;
import com.muldum.item.application.port.in.usecase.teacher.command.UpdateFinalItemUseCase;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UpdateFinalItemService implements UpdateFinalItemUseCase {

    @Override
    public ItemActionResponse updateItem(UpdateFinalItemCommand command) {
        // Minimal stub: pretend update succeeded for single item
        return new ItemActionResponse(1, 0);
    }
}

